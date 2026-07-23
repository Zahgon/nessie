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

import static java.nio.charset.StandardCharsets.UTF_8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.apache.iceberg.exceptions.NotFoundException;
import org.apache.iceberg.io.ByteBufferInputStream;
import org.apache.iceberg.io.FileIO;
import org.apache.iceberg.io.InputFile;
import org.apache.iceberg.io.OutputFile;
import org.apache.iceberg.io.PositionOutputStream;
import org.apache.iceberg.io.SeekableInputStream;
import org.apache.iceberg.view.ViewMetadata;
import org.apache.iceberg.view.ViewMetadataParser;
import tools.jackson.databind.JsonNode;

public abstract class IcebergFileIOMocking implements FileIO {

    public static String tableBase(String tableUuid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String tableMetadataLocation(String tableUuid, long snapshotId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String viewMetadataLocation(String tableUuid, long snapshotId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String manifestListLocation(String tableUuid, long snapshotId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String manifestFileLocation(String tableUuid, long snapshotId, int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String dataFileBase(String tableUuid, long snapshotId, int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String dataFilePath(String tableUuid, long snapshotId, int num, int dataFileNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String dataFilePath(String dataFilePrefix, int dataFileNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergFileIOMocking forSingleSnapshot(MockTableMetadata tableMetadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergFileIOMocking forSingleVersion(ViewMetadata viewMetadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class WrappedOutputFile implements OutputFile {

        private final ByteArrayOutputStream output = new ByteArrayOutputStream();

        private final String location;

        public WrappedOutputFile(String location) {
            this.location = location;
        }

        @Override
        public PositionOutputStream create() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PositionOutputStream createOrOverwrite() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String location() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public InputFile toInputFile() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte[] asBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static InputFile notFound(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputFile inputFile(String location, JsonNode jsonNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputFile inputFile(String location, byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputFile newOutputFile(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteFile(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
