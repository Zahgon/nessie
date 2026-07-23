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
package org.projectnessie.versioned.transfer.files;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;
import static java.nio.file.Files.createDirectories;
import static java.nio.file.Files.deleteIfExists;
import static java.nio.file.Files.isRegularFile;
import static java.nio.file.Files.move;
import static java.nio.file.Files.newOutputStream;
import jakarta.annotation.Nonnull;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.immutables.value.Value;

/**
 * Nessie exporter that creates a ZIP file.
 */
@Value.Immutable
public abstract class ZipArchiveExporter implements ExportFileSupplier {

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Builder {

        Builder outputFile(Path outputFile);

        ZipArchiveExporter build();
    }

    abstract Path outputFile();

    @Value.Lazy
    Path tempOutputFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    ZipOutputStream zipOutput() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long fixMaxFileSize(long userProvidedMaxFileSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void preValidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Path getTargetPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Set<DelayedOutputStream> activeOutputStreams = new HashSet<>();

    @Override
    @Nonnull
    public OutputStream newFileOutput(@Nonnull String fileName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void delayedFinished(DelayedOutputStream delayedOutputStream) {
        synchronized (activeOutputStreams) {
            activeOutputStreams.remove(delayedOutputStream);
        }
    }

    private final class DelayedOutputStream extends OutputStream {

        private boolean open = true;

        private final String name;

        private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        private DelayedOutputStream(String name) {
            this.name = name;
        }

        @Override
        public void write(byte[] b, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(int b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void flush() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
