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
package org.projectnessie.gc.tool.cli.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import org.projectnessie.gc.contents.LiveContentSet;
import org.projectnessie.gc.contents.LiveContentSetsRepository;
import org.projectnessie.gc.files.DeleteSummary;
import org.projectnessie.gc.files.FileDeleter;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.gc.iceberg.files.IcebergFiles;
import org.projectnessie.gc.tool.cli.options.EnvironmentDefaultProvider;
import org.projectnessie.gc.tool.cli.options.IcebergOptions;
import org.projectnessie.storage.uri.StorageUri;
import picocli.CommandLine;
import picocli.CommandLine.ExecutionException;
import picocli.CommandLine.Help.Ansi;

@CommandLine.Command(name = "deferred-deletes", mixinStandardHelpOptions = true, defaultValueProvider = EnvironmentDefaultProvider.class, description = "Delete files collected as deferred deletes, " + "must not be used with the in-memory contents-storage.")
public class DeferredDeleteFiles extends BaseLiveSetCommand {

    @CommandLine.Mixin
    IcebergOptions icebergOptions;

    @Override
    protected Integer call(LiveContentSet liveContentSet, LiveContentSetsRepository liveContentSetsRepository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class BatchDelete implements AutoCloseable {

        private final int bufferSize;

        private final FileDeleter deleter;

        private final List<FileReference> buffer;

        private final BiConsumer<StorageUri, DeleteSummary> progress;

        private StorageUri currentBase = StorageUri.of("nope://nope");

        private DeleteSummary summary = DeleteSummary.EMPTY;

        BatchDelete(int bufferSize, FileDeleter deleter, BiConsumer<StorageUri, DeleteSummary> progress) {
            this.bufferSize = bufferSize;
            this.deleter = deleter;
            this.progress = progress;
            buffer = new ArrayList<>(bufferSize);
        }

        void add(FileReference f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void flush() {
            if (!buffer.isEmpty()) {
                DeleteSummary delete = deleter.deleteMultiple(currentBase, buffer.stream());
                progress.accept(currentBase, delete);
                summary = summary.add(delete);
                buffer.clear();
            }
        }

        DeleteSummary getSummary() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
