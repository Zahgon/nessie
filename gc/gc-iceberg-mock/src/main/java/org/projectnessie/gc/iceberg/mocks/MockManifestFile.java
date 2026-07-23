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
package org.projectnessie.gc.iceberg.mocks;

import static org.apache.iceberg.types.Types.NestedField.required;
import static org.projectnessie.gc.iceberg.mocks.IcebergFileIOMocking.dataFilePath;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.avro.Schema;
import org.apache.avro.generic.IndexedRecord;
import org.apache.iceberg.DataFile;
import org.apache.iceberg.ManifestContent;
import org.apache.iceberg.ManifestFile;
import org.apache.iceberg.PartitionSpec;
import org.apache.iceberg.PartitionSpecParser;
import org.apache.iceberg.SchemaParser;
import org.apache.iceberg.avro.Avro;
import org.apache.iceberg.avro.AvroSchemaUtil;
import org.apache.iceberg.io.FileAppender;
import org.apache.iceberg.io.OutputFile;
import org.apache.iceberg.types.Types.StructType;
import org.immutables.value.Value;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Value.Immutable
public abstract class MockManifestFile implements IndexedRecord {

    @Nonnull
    public abstract String path();

    @Value.Default
    public int partitionSpecId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public ManifestContent content() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public ByteBuffer keyMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long sequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long minSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Long snapshotId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Integer addedFilesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Long addedRowsCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Integer existingFilesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Long existingRowsCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Integer deletedFilesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Nullable
    public Long deletedRowsCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int numEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract String baseDataFilePath();

    @Value.Auxiliary
    public List<MockManifestEntry> manifestEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public void write(OutputFile output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static org.apache.iceberg.Schema entrySchema(StructType partitionType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static org.apache.iceberg.Schema wrapFileSchema(StructType fileSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StructType fileType(StructType partitionType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Schema AVRO_SCHEMA = AvroSchemaUtil.convert(ManifestFile.schema(), "manifest_file");

    @Override
    @Value.Auxiliary
    public Schema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(int i, Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("EnumOrdinal")
    public Object get(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
