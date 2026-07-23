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

import static org.projectnessie.catalog.formats.iceberg.manifest.AvroSerializationContext.dataSerializationContext;
import static org.projectnessie.catalog.formats.iceberg.manifest.AvroSerializationContext.deleteSerializationContext;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import org.apache.avro.Schema;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.io.Encoder;

public abstract class IcebergManifestFileWriter implements AutoCloseable {

    private IcebergManifestFileWriter() {
    }

    public abstract IcebergManifestFileWriter append(IcebergDataFile dataFile, IcebergManifestEntryStatus status, Long fileSequenceNumber, Long sequenceNumber, Long snapshotId);

    public abstract IcebergManifestFileWriter append(IcebergManifestEntry entry);

    public abstract IcebergManifestFile finish() throws IOException;

    public static IcebergManifestFileWriter openManifestFileWriter(IcebergManifestFileWriterSpec writerSpec, OutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static DataFileWriter<IcebergManifestEntry> buildDataFileWriter(IcebergManifestFileWriterSpec writerSpec) {
        DatumWriter<IcebergManifestEntry> datumWriter = new DatumWriter<IcebergManifestEntry>() {

            private Schema writeSchema;

            private final AvroTyped<IcebergManifestEntry> avroManifestEntry = writerSpec.spec().avroBundle().schemaManifestEntry();

            @Override
            public void setSchema(Schema schema) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void write(IcebergManifestEntry datum, Encoder out) throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        return new DataFileWriter<>(datumWriter);
    }

    private static final class FileEntryWriterImpl extends IcebergManifestFileWriter {

        private final DataFileWriter<IcebergManifestEntry> entryWriter;

        private final OutputContext outputContext;

        private final IcebergManifestFile.Builder manifestFile;

        private final IcebergColumnStatsCollector statsCollector;

        FileEntryWriterImpl(DataFileWriter<IcebergManifestEntry> entryWriter, OutputContext outputContext, IcebergColumnStatsCollector statsCollector, IcebergManifestFile.Builder manifestFile) {
            this.entryWriter = entryWriter;
            this.outputContext = outputContext;
            this.manifestFile = manifestFile;
            this.statsCollector = statsCollector;
        }

        @Override
        public void close() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestFileWriter append(IcebergDataFile dataFile, IcebergManifestEntryStatus status, Long fileSequenceNumber, Long sequenceNumber, Long snapshotId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestFileWriter append(IcebergManifestEntry entry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestFile finish() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
