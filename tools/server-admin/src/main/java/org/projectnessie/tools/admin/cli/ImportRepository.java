/*
 * Copyright (C) 2024 Dremio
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
package org.projectnessie.tools.admin.cli;

import static org.projectnessie.versioned.storage.common.logic.Logics.repositoryLogic;
import jakarta.annotation.Nonnull;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import org.projectnessie.versioned.transfer.ExportImportConstants;
import org.projectnessie.versioned.transfer.ImportResult;
import org.projectnessie.versioned.transfer.NessieImporter;
import org.projectnessie.versioned.transfer.ProgressEvent;
import org.projectnessie.versioned.transfer.ProgressListener;
import org.projectnessie.versioned.transfer.files.FileImporter;
import org.projectnessie.versioned.transfer.files.ImportFileSupplier;
import org.projectnessie.versioned.transfer.files.ZipArchiveImporter;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportMeta;
import picocli.CommandLine;
import picocli.CommandLine.PicocliException;

@CommandLine.Command(name = "import", mixinStandardHelpOptions = true, description = "Imports a Nessie repository from the local file system.")
public class ImportRepository extends BaseCommand {

    static final String PATH = "--path";

    static final String ERASE_BEFORE_IMPORT = "--erase-before-import";

    static final String INPUT_BUFFER_SIZE = "--input-buffer-size";

    static final String COMMIT_BATCH_SIZE = "--commit-batch-size";

    @CommandLine.Option(names = { "-p", PATH }, paramLabel = "<import-from>", required = true, description = { "The ZIP file or directory to read the export from.", "If this parameter refers to a file, the import will assume that it is a ZIP file, otherwise a directory." })
    private Path path;

    @CommandLine.Option(names = COMMIT_BATCH_SIZE, description = "Batch size when writing commits, defaults to " + ExportImportConstants.DEFAULT_COMMIT_BATCH_SIZE + ".")
    private Integer commitBatchSize;

    @CommandLine.Option(names = INPUT_BUFFER_SIZE, description = "Input buffer size, defaults to " + ExportImportConstants.DEFAULT_BUFFER_SIZE + ".")
    private Integer inputBufferSize;

    @CommandLine.Option(names = { "-e", ERASE_BEFORE_IMPORT }, description = { "Erase an existing repository before the import is started.", "This will delete all previously existing Nessie data.", "Using this option has no effect, if the Nessie repository does not already exist." })
    private boolean erase;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ImportFileSupplier createImportFileSupplier() {
        ImportFileSupplier importFileSupplier;
        if (Files.isRegularFile(path)) {
            importFileSupplier = ZipArchiveImporter.builder().sourceZipFile(path).build();
        } else if (Files.isDirectory(path)) {
            FileImporter.Builder b = FileImporter.builder().sourceDirectory(path);
            if (inputBufferSize != null) {
                b.inputBufferSize(inputBufferSize);
            }
            importFileSupplier = b.build();
        } else {
            throw new PicocliException(String.format("No such file or directory %s", path));
        }
        return importFileSupplier;
    }

    /**
     * Mostly paints dots - but also some numbers about the progress.
     */
    private static final class ImportProgressListener implements ProgressListener {

        private final PrintWriter out;

        private int count;

        private boolean dot;

        private ExportMeta exportMeta;

        private long timeOffset;

        private long timeLast;

        ImportProgressListener(PrintWriter out) {
            this.out = out;
        }

        @Override
        public void progress(@Nonnull ProgressEvent progress, ExportMeta meta) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Duration totalDuration() {
            return Duration.ofNanos(System.nanoTime() - timeOffset);
        }

        private void startPhase() {
            count = 0;
            timeLast = timeOffset = System.nanoTime();
            dot = false;
        }

        private void endPhase() {
            if (dot) {
                out.println();
            }
        }
    }
}
