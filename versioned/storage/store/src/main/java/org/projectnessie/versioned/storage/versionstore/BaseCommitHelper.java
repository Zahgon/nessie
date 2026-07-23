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

import static com.google.common.base.Preconditions.checkState;
import static com.google.common.collect.Maps.newHashMapWithExpectedSize;
import static java.lang.String.format;
import static java.util.Collections.emptyList;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.projectnessie.model.Conflict.conflict;
import static org.projectnessie.model.Content.Type.NAMESPACE;
import static org.projectnessie.versioned.CommitValidation.CommitOperation.commitOperation;
import static org.projectnessie.versioned.CommitValidation.CommitOperationType.CREATE;
import static org.projectnessie.versioned.CommitValidation.CommitOperationType.DELETE;
import static org.projectnessie.versioned.CommitValidation.CommitOperationType.UPDATE;
import static org.projectnessie.versioned.MergeTransplantResultBase.KeyDetails.keyDetails;
import static org.projectnessie.versioned.storage.common.logic.CommitConflict.ConflictType.KEY_EXISTS;
import static org.projectnessie.versioned.storage.common.logic.CommitRetry.commitRetry;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.indexesLogic;
import static org.projectnessie.versioned.storage.common.persist.ObjId.EMPTY_OBJ_ID;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.commitConflictToConflict;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceConflictException;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceNotFound;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.hashToObjId;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.keyToStoreKey;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.objIdToHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.storeKeyToKey;
import static org.projectnessie.versioned.store.DefaultStoreWorker.contentTypeForPayload;
import static org.projectnessie.versioned.store.DefaultStoreWorker.payloadForContent;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.agrona.collections.Object2IntHashMap;
import org.projectnessie.error.BaseNessieClientServerException;
import org.projectnessie.model.Conflict;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.IdentifiedContentKey;
import org.projectnessie.model.MergeBehavior;
import org.projectnessie.model.MergeKeyBehavior;
import org.projectnessie.model.Namespace;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Commit;
import org.projectnessie.versioned.CommitValidation;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.ImmutableCommitValidation;
import org.projectnessie.versioned.MergeTransplantResultBase;
import org.projectnessie.versioned.MergeTransplantResultBase.KeyDetails;
import org.projectnessie.versioned.ReferenceConflictException;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.ReferenceRetryFailureException;
import org.projectnessie.versioned.VersionStore.CommitValidator;
import org.projectnessie.versioned.VersionStoreException;
import org.projectnessie.versioned.storage.batching.BatchingPersist;
import org.projectnessie.versioned.storage.batching.WriteBatching;
import org.projectnessie.versioned.storage.common.exceptions.CommitConflictException;
import org.projectnessie.versioned.storage.common.exceptions.CommitWrappedException;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.RetryTimeoutException;
import org.projectnessie.versioned.storage.common.exceptions.UnknownOperationResultException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreIndexElement;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.logic.CommitLogic;
import org.projectnessie.versioned.storage.common.logic.CommitRetry.RetryException;
import org.projectnessie.versioned.storage.common.logic.ConflictHandler.ConflictResolution;
import org.projectnessie.versioned.storage.common.logic.CreateCommit;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.objtypes.ContentValueObj;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class BaseCommitHelper {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseCommitHelper.class);

    final Persist persist;

    final BranchName branch;

    final Optional<Hash> referenceHash;

    final Reference reference;

    final CommitObj head;

    final CommitObj expected;

    BaseCommitHelper(@Nonnull BranchName branch, @Nonnull Optional<Hash> referenceHash, @Nonnull Persist persist, @Nonnull Reference reference, @Nullable CommitObj head) throws ReferenceNotFoundException {
        this.branch = branch;
        this.referenceHash = referenceHash;
        this.persist = persist;
        this.reference = reference;
        this.head = head;
        // Need to perform this "expected commit" load here as a validation that 'referenceHash' points
        // to an existing commit (and also to produce a "proper" exception message downstream)
        CommitObj e = head;
        if (referenceHash.isPresent()) {
            ObjId referenceObjId = hashToObjId(referenceHash.get());
            if (!referenceObjId.equals(headId())) {
                RefMapping refMapping = new RefMapping(persist);
                e = refMapping.commitInChain(branch, head, referenceHash, emptyList());
            }
        }
        this.expected = e;
    }

    ObjId headId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface CommitterSupplier<I> {

        I newCommitter(@Nonnull BranchName branch, @Nonnull Optional<Hash> referenceHash, @Nonnull Persist persist, @Nonnull Reference reference, @Nullable CommitObj head) throws ReferenceNotFoundException;
    }

    public static <I> CommitterSupplier<I> dryRunCommitterSupplier(CommitterSupplier<I> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Persist dryRunPersist(Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface CommittingFunction<R, I> {

        /**
         * Performs a committing operation attempt.
         *
         * @param impl implementation performing the committing operation
         * @param retryState The initial call to this function will receive an empty value, subsequent
         *     calls receive the parameter passed to the previous {@link RetryException}.
         */
        R perform(I impl, Optional<?> retryState) throws ReferenceNotFoundException, ReferenceConflictException, RetryException, ObjTooLargeException;
    }

    static <R, I> R committingOperation(@Nonnull String operationName, @Nonnull BranchName branch, @Nonnull Optional<Hash> referenceHash, @Nonnull Persist persist, @Nonnull CommitterSupplier<I> committerSupplier, @Nonnull CommittingFunction<R, I> committingFunction) throws ReferenceConflictException, ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void validateNamespaces(Map<ContentKey, Content> newContent, Object2IntHashMap<ContentKey> allKeysToDelete, StoreIndex<CommitOp> headIndex) throws ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateNamespacesToDeleteHaveNoChildren(Object2IntHashMap<ContentKey> allKeysToDelete, StoreIndex<CommitOp> headIndex, Consumer<Conflict> conflictConsumer) {
        @SuppressWarnings("removal")
        boolean validateNamespaces = persist.config().validateNamespaces();
        if (!validateNamespaces) {
            return;
        }
        int payloadNamespace = payloadForContent(NAMESPACE);
        allKeysToDelete.forEach((namespaceKey, payload) -> {
            if (payloadNamespace != payload) {
                return;
            }
            StoreKey storeKey = keyToStoreKey(namespaceKey);
            for (Iterator<StoreIndexElement<CommitOp>> iter = headIndex.iterator(storeKey, null, false); iter.hasNext(); ) {
                StoreIndexElement<CommitOp> el = iter.next();
                if (!el.content().action().exists()) {
                    // element does not exist - ignore
                    continue;
                }
                ContentKey elContentKey = storeKeyToKey(el.key());
                if (elContentKey == null) {
                    // not a "content object" - ignore
                    continue;
                }
                if (elContentKey.equals(namespaceKey)) {
                    // this is our namespace - ignore
                    continue;
                }
                if (allKeysToDelete.containsKey(elContentKey)) {
                    // this key is being deleted as well - ignore
                    continue;
                }
                int elLen = elContentKey.getElementCount();
                int nsLen = namespaceKey.getElementCount();
                // check if element is in the current namespace, fail it is true - this means,
                // there is a live content-key in the current namespace - must not delete the
                // namespace
                ContentKey truncatedElContentKey = elContentKey.truncateToLength(nsLen);
                int cmp = truncatedElContentKey.compareTo(namespaceKey);
                if (!(elLen < nsLen || cmp != 0)) {
                    conflictConsumer.accept(conflict(Conflict.ConflictType.NAMESPACE_NOT_EMPTY, namespaceKey, format("namespace '%s' is not empty", namespaceKey)));
                }
                if (cmp > 0) {
                    // iterated past the namespaceKey - break
                    break;
                }
            }
        });
    }

    private void validateNamespacesExistForContentKeys(Map<ContentKey, Content> newContent, StoreIndex<CommitOp> headIndex, Consumer<Conflict> conflictConsumer) {
        @SuppressWarnings("removal")
        boolean validateNamespaces = persist.config().validateNamespaces();
        if (!validateNamespaces) {
            return;
        }
        if (newContent.isEmpty()) {
            return;
        }
        Set<ContentKey> namespaceKeys = newContent.keySet().stream().filter(k -> k.getElementCount() > 1).map(ContentKey::getParent).collect(Collectors.toSet());
        for (ContentKey key : namespaceKeys) {
            Content namespaceAddedInThisCommit = newContent.get(key);
            if (namespaceAddedInThisCommit instanceof Namespace) {
                // Namespace for the current new-content-key has been added via the currently validated
                // commit. Nothing to do for `Namespace`s here.
                continue;
            }
            StoreIndexElement<CommitOp> ns = headIndex.get(keyToStoreKey(key));
            for (; ns == null || !ns.content().action().exists(); key = key.getParent(), ns = headIndex.get(keyToStoreKey(key))) {
                conflictConsumer.accept(conflict(Conflict.ConflictType.NAMESPACE_ABSENT, key, format("namespace '%s' must exist", key)));
                if (key.getElementCount() == 1) {
                    break;
                }
            }
            if (ns != null && ns.content().action().exists()) {
                CommitOp nsContent = ns.content();
                if (nsContent.payload() != payloadForContent(Content.Type.NAMESPACE)) {
                    conflictConsumer.accept(conflict(Conflict.ConflictType.NOT_A_NAMESPACE, key, format("expecting the key '%s' to be a namespace, but is not a namespace (" + "using a content object that is not a namespace as a namespace is forbidden)", key)));
                }
            }
        }
    }

    static ObjId idForExpectedContent(StoreKey key, StoreIndex<CommitOp> headIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void verifyMergeTransplantCommitPolicies(StoreIndex<CommitOp> headIndex, CommitObj inspectedCommit) throws ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitObj createMergeTransplantCommit(MergeBehaviors mergeBehaviors, Map<ContentKey, KeyDetails> keyDetailsMap, CreateCommit createCommit, Consumer<Obj> objsToStore) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void validateMergeTransplantCommit(CreateCommit createCommit, CommitValidator commitValidator, StoreIndex<CommitOp> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void bumpReferencePointer(ObjId newHead, Optional<?> retryState) throws RetryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R extends MergeTransplantResultBase, B extends MergeTransplantResultBase.Builder<R, B>> boolean recordKeyDetailsAndCheckConflicts(B mergeResult, Map<ContentKey, KeyDetails> keyDetailsMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R extends MergeTransplantResultBase, B extends MergeTransplantResultBase.Builder<R, B>> R finishMergeTransplant(boolean isEmpty, B mergeResult, ObjId newHead, boolean dryRun, boolean hasConflicts) throws RetryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Commit commitObjToCommit(CommitObj newCommit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
