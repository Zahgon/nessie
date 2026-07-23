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
package org.projectnessie.catalog.formats.iceberg.manifest;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.List;
import org.apache.avro.Schema;
import org.apache.avro.file.DataFileReader;
import org.apache.avro.file.SeekableInput;
import org.apache.avro.io.DatumReader;
import org.apache.avro.io.Decoder;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionField;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSchema;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.type.TypeReference;

public abstract class IcebergManifestFileReader implements AutoCloseable, Iterator<IcebergManifestEntry> {

    public abstract IcebergSpec spec();

    public abstract IcebergSchema schema();

    public abstract IcebergPartitionSpec partitionSpec();

    public abstract IcebergManifestContent content();

    private IcebergManifestFileReader() {
    }

    public static IcebergManifestFileReader openManifestReader(SeekableInput input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class FileEntryReader implements DatumReader<IcebergManifestEntry> {

        private Schema readSchema;

        private AvroTyped<IcebergManifestEntry> avroSchema;

        @Override
        public void setSchema(Schema schema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestEntry read(IcebergManifestEntry reuse, Decoder in) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class ManifestFileEntryReaderImpl extends IcebergManifestFileReader {

        private final DataFileReader<IcebergManifestEntry> reader;

        private final IcebergSpec spec;

        private final IcebergSchema schema;

        private final IcebergPartitionSpec partitionSpec;

        private final IcebergManifestContent content;

        private ManifestFileEntryReaderImpl(DataFileReader<IcebergManifestEntry> reader, IcebergSpec spec, IcebergSchema schema, IcebergPartitionSpec partitionSpec, IcebergManifestContent content) {
            this.reader = reader;
            this.spec = spec;
            this.schema = schema;
            this.partitionSpec = partitionSpec;
            this.content = content;
        }

        @Override
        public IcebergSpec spec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergSchema schema() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergPartitionSpec partitionSpec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestContent content() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestEntry next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
