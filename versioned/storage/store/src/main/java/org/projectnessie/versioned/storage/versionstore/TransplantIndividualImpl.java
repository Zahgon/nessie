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
package org.projectnessie.versioned.storage.versionstore;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.storage.common.logic.CreateCommit.Add.commitAdd;
import static org.projectnessie.versioned.storage.common.logic.CreateCommit.Remove.commitRemove;
import static org.projectnessie.versioned.storage.common.logic.CreateCommit.newCommitBuilder;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.indexesLogic;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.COMMIT;
import static org.projectnessie.versioned.storage.common.persist.ObjId.EMPTY_OBJ_ID;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceNotFound;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.fromCommitMeta;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.objIdToHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.toCommitMeta;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.ContentKey;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.MergeResult;
import org.projectnessie.versioned.MetadataRewriter;
import org.projectnessie.versioned.ReferenceConflictException;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.TransplantResult;
import org.projectnessie.versioned.VersionStore.TransplantOp;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreIndexElement;
import org.projectnessie.versioned.storage.common.logic.CommitLogic;
import org.projectnessie.versioned.storage.common.logic.CommitRetry.RetryException;
import org.projectnessie.versioned.storage.common.logic.CreateCommit;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.common.persist.StoredObjResult;

final class TransplantIndividualImpl extends BaseCommitHelper implements Transplant {

    TransplantIndividualImpl(@Nonnull BranchName branch, @Nonnull Optional<Hash> referenceHash, @Nonnull Persist persist, @Nonnull Reference reference, @Nullable CommitObj head) throws ReferenceNotFoundException {
        super(branch, referenceHash, persist, reference, head);
    }

    @Override
    public TransplantResult transplant(Optional<?> retryState, TransplantOp transplantOp) throws ReferenceNotFoundException, RetryException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CreateCommit cloneCommit(MetadataRewriter<CommitMeta> updateCommitMetadata, CommitObj sourceCommit, StoreIndex<CommitOp> sourceParentIndex, ObjId newHead) {
        CreateCommit.Builder createCommitBuilder = newCommitBuilder().parentCommitId(newHead);
        CommitMeta commitMeta = toCommitMeta(sourceCommit);
        CommitMeta updatedMeta = updateCommitMetadata.rewriteSingle(commitMeta);
        fromCommitMeta(updatedMeta, createCommitBuilder);
        IndexesLogic indexesLogic = indexesLogic(persist);
        for (StoreIndexElement<CommitOp> el : indexesLogic.commitOperations(sourceCommit)) {
            ObjId expectedId = idForExpectedContent(el.key(), sourceParentIndex);
            CommitOp op = el.content();
            if (op.action().exists()) {
                createCommitBuilder.addAdds(commitAdd(el.key(), op.payload(), requireNonNull(op.value()), expectedId, op.contentId()));
            } else {
                createCommitBuilder.addRemoves(commitRemove(el.key(), op.payload(), requireNonNull(expectedId, "expectedId"), op.contentId()));
            }
        }
        return createCommitBuilder.build();
    }

    MergeTransplantContext loadSourceCommitsForTransplant(TransplantOp transplantOp) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
