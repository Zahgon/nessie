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
import org.apache.avro.Schema;
import org.apache.avro.file.DataFileReader;
import org.apache.avro.file.SeekableInput;
import org.apache.avro.io.DatumReader;
import org.apache.avro.io.Decoder;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;

public abstract class IcebergManifestListReader implements AutoCloseable, Iterator<IcebergManifestFile> {

    public abstract IcebergSpec spec();

    public abstract long snapshotId();

    public abstract long parentSnapshotId();

    public abstract long sequenceNumber();

    private IcebergManifestListReader() {
    }

    public static IcebergManifestListReader openManifestListReader(SeekableInput input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ListEntryReader implements DatumReader<IcebergManifestFile> {

        private Schema readSchema;

        private AvroTyped<IcebergManifestFile> avroSchema;

        @Override
        public void setSchema(Schema schema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestFile read(IcebergManifestFile reuse, Decoder in) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class ManifestListReaderImplList extends IcebergManifestListReader {

        private final DataFileReader<IcebergManifestFile> reader;

        private final IcebergSpec spec;

        private final long snapshotId;

        private final long parentSnapshotId;

        private final long sequenceNumber;

        private ManifestListReaderImplList(DataFileReader<IcebergManifestFile> reader, IcebergSpec spec, long snapshotId, long parentSnapshotId, long sequenceNumber) {
            this.reader = reader;
            this.spec = spec;
            this.snapshotId = snapshotId;
            this.parentSnapshotId = parentSnapshotId;
            this.sequenceNumber = sequenceNumber;
        }

        @Override
        public IcebergSpec spec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long snapshotId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long parentSnapshotId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long sequenceNumber() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergManifestFile next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
