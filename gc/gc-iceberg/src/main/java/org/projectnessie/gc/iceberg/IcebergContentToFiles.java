/*
 * Copyright (C) 2022 Dremio
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.projectnessie.gc.iceberg;

import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Content.Type.ICEBERG_VIEW;
import static org.projectnessie.storage.uri.StorageUri.SCHEME_FILE;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.MustBeClosed;
import jakarta.annotation.Nonnull;
import java.io.IOException;
import java.net.URI;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.iceberg.ManifestFile;
import org.apache.iceberg.ManifestReaderUtil;
import org.apache.iceberg.PartitionSpec;
import org.apache.iceberg.PartitionStatisticsFile;
import org.apache.iceberg.Snapshot;
import org.apache.iceberg.StatisticsFile;
import org.apache.iceberg.TableMetadata;
import org.apache.iceberg.TableMetadataParser;
import org.apache.iceberg.io.CloseableIterable;
import org.apache.iceberg.io.FileIO;
import org.apache.iceberg.view.ViewMetadata;
import org.apache.iceberg.view.ViewMetadataParser;
import org.immutables.value.Value;
import org.projectnessie.gc.contents.ContentReference;
import org.projectnessie.gc.expire.ContentToFiles;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.model.Content;
import org.projectnessie.storage.uri.StorageUri;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Provides functionality to extract information about files and base locations from Iceberg
 * content, which is the one Iceberg table snapshot referred to by a Nessie commit.
 */
@Value.Immutable
public abstract class IcebergContentToFiles implements ContentToFiles {

    private static final Logger LOGGER = LoggerFactory.getLogger(IcebergContentToFiles.class);

    static final String ICEBERG_NOT_FOUND_EXCEPTION = "org.apache.iceberg.exceptions.NotFoundException";

    static final String S3_KEY_NOT_FOUND_EXCEPTION = "software.amazon.awssdk.services.s3.model.NoSuchKeyException";

    static final String GCS_STORAGE_EXCEPTION = "com.google.cloud.storage.StorageException";

    static final String ADLS_BLOB_STORAGE_EXCEPTION = "com.azure.storage.blob.models.BlobStorageException";

    static final String GCS_NOT_FOUND_START = "404 Not Found";

    static final String ADLS_PATH_NOT_FOUND_CODE = "PathNotFound";

    static final String ADLS_BLOB_NOT_FOUND_CODE = "BlobNotFound";

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Builder {

        @CanIgnoreReturnValue
        Builder io(FileIO io);

        IcebergContentToFiles build();
    }

    abstract FileIO io();

    @Override
    @MustBeClosed
    public Stream<FileReference> extractFiles(ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<FileReference> extractViewFiles(ContentReference contentReference) {
        FileIO io = io();
        ViewMetadata viewMetadata;
        try {
            viewMetadata = ViewMetadataParser.read(io.newInputFile(contentReference.metadataLocation()));
        } catch (Exception notFoundCandidate) {
            return handleNotFound(contentReference, notFoundCandidate, "View");
        }
        Stream<StorageUri> allFiles = Stream.of(metadataStorageUri(contentReference));
        StorageUri baseUri = baseUri(viewMetadata, contentReference);
        return extractFilesRelativize(allFiles, baseUri);
    }

    @SuppressWarnings("Slf4jSignOnlyFormat")
    private Stream<FileReference> extractTableFiles(ContentReference contentReference) {
        FileIO io = io();
        TableMetadata tableMetadata;
        try {
            tableMetadata = TableMetadataParser.read(io, contentReference.metadataLocation());
        } catch (Exception notFoundCandidate) {
            return handleNotFound(contentReference, notFoundCandidate, "Table");
        }
        long snapshotId = Objects.requireNonNull(contentReference.snapshotId(), "Iceberg content is expected to have a non-null snapshot-ID");
        Snapshot snapshot = snapshotId < 0L ? tableMetadata.currentSnapshot() : tableMetadata.snapshot(snapshotId);
        Stream<StorageUri> allFiles = elementaryUrisFromSnapshot(snapshot, contentReference);
        if (snapshot != null) {
            long effectiveSnapshotId = snapshot.snapshotId();
            allFiles = Stream.concat(allFiles, tableMetadata.statisticsFiles().stream().filter(s -> s.snapshotId() == effectiveSnapshotId).map(StatisticsFile::path).map(StorageUri::of));
            allFiles = Stream.concat(allFiles, tableMetadata.partitionStatisticsFiles().stream().filter(s -> s.snapshotId() == effectiveSnapshotId).map(PartitionStatisticsFile::path).map(StorageUri::of));
            Map<Integer, PartitionSpec> specsById = tableMetadata.specsById();
            allFiles = Stream.concat(allFiles, Stream.of("").// .flatMap() for lazy loading
            flatMap(x -> {
                try {
                    @SuppressWarnings("MustBeClosedChecker")
                    Stream<StorageUri> r = allManifestsAndDataFiles(io, snapshot, specsById, contentReference);
                    return r;
                } catch (Exception e) {
                    String msg = "Failed to get manifest files for " + contentReference.contentType() + " " + contentReference.contentKey() + ", content-ID " + contentReference.contentId() + " at commit " + contentReference.commitId() + " via " + contentReference.metadataLocation();
                    LOGGER.error("{}", msg, e);
                    throw new RuntimeException(msg, e);
                }
            }));
        }
        StorageUri baseUri = baseUri(tableMetadata, contentReference);
        return extractFilesRelativize(allFiles, baseUri);
    }

    private static Stream<FileReference> extractFilesRelativize(Stream<StorageUri> allFiles, StorageUri baseUri) {
        // StorageUri.relativize() returns the file's URI unchanged, if the file is not located under
        // 'baseUri', yielding a FileReference with an absolute path.
        return allFiles.map(baseUri::relativize).map(u -> FileReference.of(u, baseUri, -1L));
    }

    @SuppressWarnings({ "ReferenceEquality", "Slf4jSignOnlyFormat" })
    private static Stream<FileReference> handleNotFound(ContentReference contentReference, Exception notFoundCandidate, String kind) {
        boolean notFound = false;
        for (Throwable c = notFoundCandidate; c != null; c = c.getCause()) {
            switch(c.getClass().getName()) {
                case ICEBERG_NOT_FOUND_EXCEPTION, S3_KEY_NOT_FOUND_EXCEPTION ->
                    notFound = true;
                case GCS_STORAGE_EXCEPTION ->
                    {
                        if (c.getMessage().startsWith(GCS_NOT_FOUND_START)) {
                            notFound = true;
                        }
                    }
                case ADLS_BLOB_STORAGE_EXCEPTION ->
                    {
                        String message = c.getMessage();
                        if (message.contains(ADLS_PATH_NOT_FOUND_CODE) || message.contains(ADLS_BLOB_NOT_FOUND_CODE)) {
                            notFound = true;
                        }
                    }
                default ->
                    {
                    }
            }
            if (notFound || c == c.getCause()) {
                break;
            }
        }
        if (notFound) {
            // It is safe to assume that a missing table-metadata means no referenced files.
            // A table-metadata can be missing, because a previous Nessie GC "sweep" phase deleted it.
            LOGGER.info("{} metadata {} for snapshot ID {} for content-key {} at Nessie commit {} does not exist, probably already deleted, assuming no files", kind, contentReference.metadataLocation(), contentReference.snapshotId(), contentReference.contentKey(), contentReference.commitId());
            return Stream.empty();
        }
        String msg = "Failed to extract content of " + contentReference.contentType() + " " + contentReference.contentKey() + ", content-ID " + contentReference.contentId() + " at commit " + contentReference.commitId() + " via " + contentReference.metadataLocation();
        LOGGER.error("{}", msg, notFoundCandidate);
        throw new RuntimeException(msg, notFoundCandidate);
    }

    @MustBeClosed
    static Stream<StorageUri> allManifestsAndDataFiles(FileIO io, Snapshot snapshot, Map<Integer, PartitionSpec> specsById, ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Stream<ManifestFile> allManifests(FileIO io, Map<Integer, PartitionSpec> specsById, Snapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    static Stream<StorageUri> allDataAndDeleteFiles(FileIO io, Map<Integer, PartitionSpec> specsById, ManifestFile manifestFile, ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StorageUri checkUri(String type, String location, ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Stream<StorageUri> elementaryUrisFromSnapshot(Snapshot snapshot, ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static StorageUri metadataStorageUri(ContentReference contentReference) {
        String metadataLocation = Preconditions.checkNotNull(contentReference.metadataLocation(), "Iceberg content is expected to have a non-null metadata-location for content-key %s on commit %s", contentReference.contentKey(), contentReference.commitId());
        StorageUri metadataLoc = checkUri("metadata", metadataLocation, contentReference);
        return metadataLoc;
    }

    static StorageUri baseUri(@Nonnull TableMetadata tableMetadata, @Nonnull ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StorageUri baseUri(@Nonnull ViewMetadata viewMetadata, @Nonnull ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StorageUri baseUri(@Nonnull String location, @Nonnull ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StorageUri manifestFileUri(@Nonnull ManifestFile mf, @Nonnull ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StorageUri dataFileUri(@Nonnull String dataFilePath, @Nonnull ContentReference contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
