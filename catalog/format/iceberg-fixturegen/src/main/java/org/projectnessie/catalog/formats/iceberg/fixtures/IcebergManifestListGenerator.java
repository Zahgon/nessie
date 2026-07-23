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
import java.util.function.Function;
import java.util.function.Supplier;
import org.immutables.value.Value;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergFileFormat;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestFile;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestListWriter;
import org.projectnessie.catalog.formats.iceberg.manifest.IcebergManifestListWriterSpec;
import org.projectnessie.nessie.immutables.NessieImmutable;

/**
 * Used to generate an Iceberg manifest-list based on {@link IcebergManifestFileGenerator} and
 * {@link IcebergSchemaGenerator}, number of referenced manifest-files and some Avro parameters are
 * configurable.
 */
@NessieImmutable
public abstract class IcebergManifestListGenerator {

    public abstract IcebergSchemaGenerator generator();

    public abstract int manifestFileCount();

    public abstract String basePath();

    public abstract Function<String, OutputStream> output();

    @Value.Default
    public long sequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long snapshotId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public UUID commitId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int attempt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public String avroCompression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ImmutableIcebergManifestListGenerator.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String generate(Supplier<IcebergManifestFile> manifestFileSupplier) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
