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
package org.projectnessie.versioned.transfer;

import static org.projectnessie.versioned.transfer.ExportImportConstants.DEFAULT_ATTACHMENT_BATCH_SIZE;
import static org.projectnessie.versioned.transfer.ExportImportConstants.DEFAULT_COMMIT_BATCH_SIZE;
import static org.projectnessie.versioned.transfer.ExportImportConstants.EXPORT_METADATA;
import static org.projectnessie.versioned.transfer.ExportImportConstants.HEADS_AND_FORKS;
import static org.projectnessie.versioned.transfer.ExportImportConstants.REPOSITORY_DESCRIPTION;
import java.io.IOException;
import java.io.InputStream;
import org.immutables.value.Value;
import org.projectnessie.versioned.StoreWorker;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.logic.Logics;
import org.projectnessie.versioned.storage.common.logic.ReferenceLogic;
import org.projectnessie.versioned.storage.common.logic.RepositoryLogic;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.store.DefaultStoreWorker;
import org.projectnessie.versioned.transfer.files.ImportFileSupplier;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportMeta;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.HeadsAndForks;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.RepositoryDescriptionProto;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@Value.Immutable
public abstract class NessieImporter {

    public static NessieImporter.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("UnusedReturnValue")
    public interface Builder {

        /**
         * Specify the {@code Persist} to use.
         */
        Builder persist(Persist persist);

        Builder referenceLogic(ReferenceLogic referenceLogic);

        Builder repositoryLogic(RepositoryLogic repositoryLogic);

        Builder indexesLogic(IndexesLogic indexesLogic);

        /**
         * Optional, specify a custom {@link ObjectMapper}.
         */
        Builder objectMapper(ObjectMapper objectMapper);

        /**
         * Optional, specify a custom {@link StoreWorker}.
         */
        Builder storeWorker(StoreWorker storeWorker);

        /**
         * Optional, specify the number of commit log entries to be written at once, defaults to {@value
         * ExportImportConstants#DEFAULT_COMMIT_BATCH_SIZE}.
         */
        Builder commitBatchSize(int commitBatchSize);

        /**
         * Optional, specify the number of content attachments to be written at once, defaults to
         * {@value ExportImportConstants#DEFAULT_ATTACHMENT_BATCH_SIZE}.
         */
        Builder attachmentBatchSize(int attachmentBatchSize);

        Builder progressListener(ProgressListener progressListener);

        Builder importFileSupplier(ImportFileSupplier importFileSupplier);

        NessieImporter build();
    }

    abstract Persist persist();

    @Value.Default
    ReferenceLogic referenceLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    RepositoryLogic repositoryLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    IndexesLogic indexesLogic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int commitBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    int attachmentBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    StoreWorker storeWorker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    ObjectMapper objectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    ProgressListener progressListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract ImportFileSupplier importFileSupplier();

    @SuppressWarnings("resource")
    public RepositoryDescriptionProto loadRepositoryDescription() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("resource")
    public HeadsAndForks loadHeadsAndForks() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImportResult importNessieRepository() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("resource")
    private ExportMeta loadExportMeta() throws IOException {
        ExportMeta exportMeta;
        try (InputStream input = importFileSupplier().newFileInput(EXPORT_METADATA)) {
            exportMeta = ExportMeta.parseFrom(input);
        }
        return exportMeta;
    }
}
