/*
 * Copyright (C) 2023 Dremio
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
package org.projectnessie.catalog.formats.iceberg.fixtures;

import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableProperties.AVRO_COMPRESSION;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.avro.generic.GenericData;
import org.immutables.value.Value;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergDataContent;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergDataFile;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergFileFormat;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestContent;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestEntryStatus;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestFile;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestFileWriter;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestFileWriterSpec;
import org.projectnessie.nessie.immutables.NessieImmutable;

/**
 * Used to generate an Iceberg manifest-file based {@link IcebergSchemaGenerator}, number of files
 * in the manifest-file and some Avro parameters are configurable.
 */
@NessieImmutable
public abstract class IcebergManifestFileGenerator {

    public abstract IcebergSchemaGenerator generator();

    public abstract int addDataFiles();

    public abstract String basePath();

    public abstract Function<String, OutputStream> output();

    @Value.Default
    public long sequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long fileSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long minSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long addedSnapshotId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public String avroCompression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ImmutableIcebergManifestFileGenerator.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String randomManifestFileName(UUID commitId, int seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Supplier<IcebergManifestFile> createSupplier(UUID commitId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IcebergManifestFile generate(String manifestPath) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
