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
package org.projectnessie.versioned.transfer;

import static org.projectnessie.versioned.transfer.ExportImportConstants.DEFAULT_BUFFER_SIZE;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import jakarta.annotation.Nullable;
import java.io.IOException;
import java.net.URL;
import java.time.Clock;
import java.util.List;
import org.immutables.value.Value;
import org.projectnessie.versioned.StoreWorker;
import org.projectnessie.versioned.VersionStore;
import org.projectnessie.versioned.storage.common.logic.CommitLogic;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.logic.Logics;
import org.projectnessie.versioned.storage.common.logic.ReferenceLogic;
import org.projectnessie.versioned.storage.common.logic.RepositoryLogic;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.store.DefaultStoreWorker;
import org.projectnessie.versioned.transfer.files.ExportFileSupplier;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportMeta;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportVersion;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@Value.Immutable
public abstract class NessieExporter {

    public static final String NAMED_REFS_PREFIX = "named-refs";

    public static final String COMMITS_PREFIX = "commits";

    public static final String CUSTOM_PREFIX = "custom";

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Builder {

        /**
         * Specify the {@code Persist} to use.
         */
        @CanIgnoreReturnValue
        Builder persist(Persist persist);

        @CanIgnoreReturnValue
        Builder commitLogic(CommitLogic commitLogic);

        @CanIgnoreReturnValue
        Builder referenceLogic(ReferenceLogic referenceLogic);

        @CanIgnoreReturnValue
        Builder repositoryLogic(RepositoryLogic repositoryLogic);

        @CanIgnoreReturnValue
        Builder indexesLogic(IndexesLogic indexesLogic);

        @CanIgnoreReturnValue
        Builder versionStore(VersionStore store);

        /**
         * Optional, specify a custom {@link ObjectMapper}.
         */
        @CanIgnoreReturnValue
        Builder objectMapper(ObjectMapper objectMapper);

        /**
         * Optional, specify a custom {@link StoreWorker}.
         */
        @CanIgnoreReturnValue
        Builder storeWorker(StoreWorker storeWorker);

        /**
         * Optional, specify a different buffer size than the default value of {@value
         * ExportImportConstants#DEFAULT_BUFFER_SIZE}.
         */
        @CanIgnoreReturnValue
        Builder outputBufferSize(int outputBufferSize);

        /**
         * Maximum size of a file containing commits or named references. Default is to write everything
         * into a single file.
         */
        @CanIgnoreReturnValue
        Builder maxFileSize(long maxFileSize);

        /**
         * The expected number of commits in the Nessie repository, default is {@value
         * ExportImportConstants#DEFAULT_EXPECTED_COMMIT_COUNT}.
         */
        @CanIgnoreReturnValue
        Builder expectedCommitCount(int expectedCommitCount);

        @CanIgnoreReturnValue
        Builder progressListener(ProgressListener progressListener);

        @CanIgnoreReturnValue
        Builder exportFileSupplier(ExportFileSupplier exportFileSupplier);

        @CanIgnoreReturnValue
        Builder fullScan(boolean fullScan);

        @CanIgnoreReturnValue
        Builder contentsFromBranch(String branchName);

        @CanIgnoreReturnValue
        Builder contentsBatchSize(int batchSize);

        /**
         * Optional, specify the number of commit log entries to be written at once, defaults to {@value
         * ExportImportConstants#DEFAULT_COMMIT_BATCH_SIZE}.
         */
        @CanIgnoreReturnValue
        Builder commitBatchSize(int commitBatchSize);

        @CanIgnoreReturnValue
        Builder exportVersion(int exportVersion);

        @CanIgnoreReturnValue
        Builder addGenericObjectResolvers(URL element);

        NessieExporter build();
    }

    abstract Persist persist();

    @Value.Default
    CommitLogic commitLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    ReferenceLogic referenceLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    RepositoryLogic repositoryLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    IndexesLogic indexesLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    abstract VersionStore versionStore();

    @Value.Lazy
    Clock clock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    boolean fullScan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    String contentsFromBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int contentsBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    ObjectMapper objectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    StoreWorker storeWorker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int outputBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    long maxFileSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int expectedCommitCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int commitBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int exportVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract List<URL> genericObjectResolvers();

    abstract ExportFileSupplier exportFileSupplier();

    @Value.Default
    ProgressListener progressListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExportMeta exportNessieRepository() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
