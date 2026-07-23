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

import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.storage.common.indexes.StoreIndexElement.indexElement;
import static org.projectnessie.versioned.storage.common.objtypes.CommitOp.Action.ADD;
import static org.projectnessie.versioned.storage.common.objtypes.CommitOp.Action.REMOVE;
import static org.projectnessie.versioned.storage.common.objtypes.CommitOp.commitOp;
import static org.projectnessie.versioned.storage.common.objtypes.CommitOp.contentIdMaybe;
import static org.projectnessie.versioned.storage.common.objtypes.ContentValueObj.contentValue;
import java.io.IOException;
import java.io.InputStream;
import org.projectnessie.model.Content;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.batching.BatchingPersist;
import org.projectnessie.versioned.storage.batching.WriteBatching;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RetryTimeoutException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.logic.ImmutableRepositoryDescription;
import org.projectnessie.versioned.storage.common.logic.RepositoryDescription;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.objtypes.ContentValueObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.Commit;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportMeta;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.HeadsAndForks;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.Operation;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.RelatedObj;

abstract class ImportPersistCommon extends ImportCommon {

    protected final BatchingPersist persist;

    ImportPersistCommon(ExportMeta exportMeta, NessieImporter importer) {
        super(exportMeta, importer);
        this.persist = WriteBatching.builder().persist(requireNonNull(importer.persist())).batchSize(importer.commitBatchSize()).optimistic(true).build().create();
    }

    @Override
    ImportResult importRepo() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void importFinalize(HeadsAndForks headsAndForks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    long importCommits() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    long importGeneric() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void markRepositoryImported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract void processCommit(Commit commit) throws IOException, ObjTooLargeException;

    abstract void processGeneric(RelatedObj genericObj) throws IOException, ObjTooLargeException;

    void processCommitOp(StoreIndex<CommitOp> index, Operation op, StoreKey storeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
