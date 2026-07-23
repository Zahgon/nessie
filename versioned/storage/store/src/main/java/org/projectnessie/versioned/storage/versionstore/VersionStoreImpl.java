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
import static com.google.common.collect.Maps.newHashMapWithExpectedSize;
import static java.util.Collections.emptyList;
import static java.util.Collections.singleton;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.model.IdentifiedContentKey.identifiedContentKeyFromContent;
import static org.projectnessie.nessie.relocated.protobuf.ByteString.copyFromUtf8;
import static org.projectnessie.versioned.ContentResult.contentResult;
import static org.projectnessie.versioned.ReferenceHistory.ReferenceHistoryElement.referenceHistoryElement;
import static org.projectnessie.versioned.storage.common.indexes.StoreIndexes.emptyImmutableIndex;
import static org.projectnessie.versioned.storage.common.logic.CommitLogQuery.commitLogQuery;
import static org.projectnessie.versioned.storage.common.logic.DiffQuery.diffQuery;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.consistencyLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.indexesLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.referenceLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.repositoryLogic;
import static org.projectnessie.versioned.storage.common.logic.PagingToken.fromString;
import static org.projectnessie.versioned.storage.common.logic.PagingToken.pagingToken;
import static org.projectnessie.versioned.storage.common.logic.ReferencesQuery.referencesQuery;
import static org.projectnessie.versioned.storage.common.objtypes.CommitOp.COMMIT_OP_SERIALIZER;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.COMMIT;
import static org.projectnessie.versioned.storage.common.persist.ObjId.EMPTY_OBJ_ID;
import static org.projectnessie.versioned.storage.common.persist.Reference.reference;
import static org.projectnessie.versioned.storage.versionstore.BaseCommitHelper.committingOperation;
import static org.projectnessie.versioned.storage.versionstore.BaseCommitHelper.dryRunCommitterSupplier;
import static org.projectnessie.versioned.storage.versionstore.KeyRanges.keyRanges;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.NO_ANCESTOR;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.asBranchName;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.asTagName;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.namedRefToRefName;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.objectNotFound;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceAlreadyExists;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceConflictException;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceNotFound;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.referenceToNamedRef;
import static org.projectnessie.versioned.storage.versionstore.RefMapping.verifyExpectedHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.CONTENT_DISCRIMINATOR;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.hashToObjId;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.keyToStoreKey;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.keyToStoreKeyMin;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.keyToStoreKeyNoVariant;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.objIdToHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.storeKeyToKey;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.toCommitMeta;
import static org.projectnessie.versioned.store.DefaultStoreWorker.contentTypeForPayload;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.annotation.CheckForNull;
import org.projectnessie.model.CommitConsistency;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.IdentifiedContentKey;
import org.projectnessie.model.Operation;
import org.projectnessie.model.RepositoryConfig;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Commit;
import org.projectnessie.versioned.CommitResult;
import org.projectnessie.versioned.ContentResult;
import org.projectnessie.versioned.DetachedRef;
import org.projectnessie.versioned.Diff;
import org.projectnessie.versioned.GetNamedRefsParams;
import org.projectnessie.versioned.GetNamedRefsParams.RetrieveOptions;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.ImmutableReferenceAssignedResult;
import org.projectnessie.versioned.ImmutableReferenceCreatedResult;
import org.projectnessie.versioned.ImmutableReferenceDeletedResult;
import org.projectnessie.versioned.ImmutableReferenceHistory;
import org.projectnessie.versioned.ImmutableReferenceInfo;
import org.projectnessie.versioned.ImmutableRepositoryInformation;
import org.projectnessie.versioned.KeyEntry;
import org.projectnessie.versioned.MergeConflictException;
import org.projectnessie.versioned.MergeResult;
import org.projectnessie.versioned.MergeTransplantResultBase;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.Ref;
import org.projectnessie.versioned.ReferenceAlreadyExistsException;
import org.projectnessie.versioned.ReferenceAssignedResult;
import org.projectnessie.versioned.ReferenceConflictException;
import org.projectnessie.versioned.ReferenceCreatedResult;
import org.projectnessie.versioned.ReferenceDeletedResult;
import org.projectnessie.versioned.ReferenceHistory;
import org.projectnessie.versioned.ReferenceInfo;
import org.projectnessie.versioned.ReferenceInfo.CommitsAheadBehind;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.RelativeCommitSpec;
import org.projectnessie.versioned.RepositoryInformation;
import org.projectnessie.versioned.TagName;
import org.projectnessie.versioned.TransplantResult;
import org.projectnessie.versioned.VersionStore;
import org.projectnessie.versioned.paging.FilteringPaginationIterator;
import org.projectnessie.versioned.paging.PaginationIterator;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.RetryTimeoutException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreIndexElement;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.logic.CommitLogic;
import org.projectnessie.versioned.storage.common.logic.ConsistencyLogic;
import org.projectnessie.versioned.storage.common.logic.DiffEntry;
import org.projectnessie.versioned.storage.common.logic.DiffPagedResult;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.logic.PagedResult;
import org.projectnessie.versioned.storage.common.logic.PagingToken;
import org.projectnessie.versioned.storage.common.logic.ReferenceLogic;
import org.projectnessie.versioned.storage.common.logic.RepositoryDescription;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.versionstore.BaseCommitHelper.CommitterSupplier;

public class VersionStoreImpl implements VersionStore {

    public static final int GET_KEYS_CONTENT_BATCH_SIZE = 50;

    private final Persist persist;

    @SuppressWarnings("unused")
    public VersionStoreImpl() {
        this(null);
    }

    public VersionStoreImpl(Persist persist) {
        this.persist = persist;
    }

    @Nonnull
    @Override
    public RepositoryInformation getRepositoryInformation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Hash noAncestorHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash hashOnReference(NamedRef namedRef, Optional<Hash> hashOnReference, List<RelativeCommitSpec> relativeLookups) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceCreatedResult create(NamedRef namedRef, Optional<Hash> targetHash) throws ReferenceNotFoundException, ReferenceAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceAssignedResult assign(NamedRef namedRef, Hash expectedHash, Hash targetHash) throws ReferenceNotFoundException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceDeletedResult delete(NamedRef namedRef, Hash hash) throws ReferenceNotFoundException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceHistory getReferenceHistory(String refName, Integer headCommitsToScan) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CommitConsistency statusToCommitConsistency(ConsistencyLogic.CommitStatus commitStatus) {
        if (commitStatus.commit() == null) {
            if (EMPTY_OBJ_ID.equals(commitStatus.id())) {
                return CommitConsistency.COMMIT_CONSISTENT;
            }
            return CommitConsistency.COMMIT_INCONSISTENT;
        }
        if (!commitStatus.indexObjectsAvailable()) {
            return CommitConsistency.COMMIT_INCONSISTENT;
        }
        if (!commitStatus.contentObjectsAvailable()) {
            return CommitConsistency.COMMIT_CONTENT_INCONSISTENT;
        }
        return CommitConsistency.COMMIT_CONSISTENT;
    }

    /**
     * Evaluates the state of the commit log for {@link #getReferenceHistory(String, Integer)}, if
     * requested. This function returns a result that represents the consistency of the commit log
     * including <em>direct</em> secondary parent commits, the consistency of the "worst" commit.
     */
    @SuppressWarnings("EnumOrdinal")
    private CommitConsistency checkCommitLog(ConsistencyLogic consistencyLogic, CommitObj headCommit, Integer headCommitsToScan, ReferenceHistory.ReferenceHistoryElement current) {
        if (headCommitsToScan == null || headCommitsToScan <= 0) {
            return CommitConsistency.NOT_CHECKED;
        }
        if (current.commitConsistency() == CommitConsistency.COMMIT_INCONSISTENT) {
            // The HEAD commit is inconsistent - do not check the log (it can't be more consistent)
            return CommitConsistency.COMMIT_INCONSISTENT;
        }
        if (headCommit == null) {
            // "no commit" - empty reference (EMPTY_OBJ_ID)
            return CommitConsistency.COMMIT_CONSISTENT;
        }
        // This function will check at max 1000 commits in the commit log, or until the configured
        // recorded reference-history interval.
        int toScan = Math.min(headCommitsToScan, 1000);
        long nowMicros = persist.config().currentTimeMicros();
        long inconsistencyWindow = TimeUnit.SECONDS.toMicros(persist.config().referencePreviousHeadTimeSpanSeconds());
        // Start with the HEAD's direct parent, the HEAD itself is checked elsewhere.
        ObjId commitId = headCommit.directParent();
        // The "initial" result of the commit log cannot be better than the state of the HEAD, so start
        // with the HEAD's state.
        CommitConsistency result = current.commitConsistency();
        ConsistencyLogic.CommitStatusCallback<ReferenceHistory.ReferenceHistoryElement> checkCallback = commitStatus -> {
            CommitObj commit = commitStatus.commit();
            return referenceHistoryElement(objIdToHash(commitStatus.id()), statusToCommitConsistency(commitStatus), commit != null ? toCommitMeta(commit) : null);
        };
        while (toScan-- > 0) {
            if (commitId.equals(EMPTY_OBJ_ID)) {
                break;
            }
            CommitObj currentCommit;
            try {
                currentCommit = persist.fetchTypedObj(commitId, COMMIT, CommitObj.class);
            } catch (ObjNotFoundException e) {
                return CommitConsistency.COMMIT_INCONSISTENT;
            }
            if (nowMicros - currentCommit.created() > inconsistencyWindow) {
                break;
            }
            ReferenceHistory.ReferenceHistoryElement elem = consistencyLogic.checkCommit(commitId, checkCallback);
            if (elem.commitConsistency().ordinal() > result.ordinal()) {
                // State of the checked commit is worse than the current state.
                result = elem.commitConsistency();
            }
            for (ObjId secondaryParent : currentCommit.secondaryParents()) {
                elem = consistencyLogic.checkCommit(secondaryParent, checkCallback);
                if (elem.commitConsistency().ordinal() > result.ordinal()) {
                    // State of the checked commit is worse than the current state.
                    result = elem.commitConsistency();
                }
            }
            if (result == CommitConsistency.COMMIT_INCONSISTENT) {
                // This is the worst state, can return immediately.
                return result;
            }
            commitId = currentCommit.directParent();
        }
        return result;
    }

    @Override
    public ReferenceInfo<CommitMeta> getNamedRef(String refName, GetNamedRefsParams params) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<CommitObj> headForBaseReference(RefMapping refMapping, GetNamedRefsParams params) throws ReferenceNotFoundException {
        NamedRef baseReference = params.getBaseReference();
        if (baseReference == null) {
            return Optional.empty();
        }
        Reference ref = refMapping.resolveNamedRef(baseReference);
        try {
            return Optional.ofNullable(commitLogic(persist).headCommit(ref));
        } catch (ObjNotFoundException e) {
            throw referenceNotFound(baseReference);
        }
    }

    @Override
    public PaginationIterator<ReferenceInfo<CommitMeta>> getNamedRefs(GetNamedRefsParams params, String pagingToken) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ReferenceInfo<CommitMeta> buildReferenceInfo(GetNamedRefsParams params, Optional<CommitObj> baseRefHead, CommitLogic commitLogic, NamedRef namedRef, CommitObj head) throws ObjNotFoundException {
        ImmutableReferenceInfo.Builder<CommitMeta> refInfo = ReferenceInfo.<CommitMeta>builder().namedRef(namedRef);
        if (head != null) {
            refInfo.hash(objIdToHash(head.id()));
            RetrieveOptions opts = params.getBranchRetrieveOptions();
            if (namedRef instanceof TagName) {
                opts = params.getTagRetrieveOptions();
            }
            if (opts.isRetrieveCommitMetaForHead()) {
                refInfo.addParentHashes(objIdToHash(head.directParent()));
                head.secondaryParents().forEach(p -> refInfo.addParentHashes(objIdToHash(p)));
                refInfo.headCommitMeta(toCommitMeta(head)).commitSeq(head.seq());
            }
            if (!namedRef.equals(params.getBaseReference()) && (opts.isComputeAheadBehind() || opts.isComputeCommonAncestor())) {
                if (baseRefHead.isPresent()) {
                    CommitObj baseHead = baseRefHead.get();
                    try {
                        ObjId commonAncestorId = commitLogic.findCommonAncestor(baseHead.id(), head.id());
                        refInfo.commonAncestor(objIdToHash(commonAncestorId));
                        if (opts.isComputeAheadBehind()) {
                            CommitObj commonAncestor = commitLogic.fetchCommit(commonAncestorId);
                            long commonAncestorSeq = commonAncestor.seq();
                            refInfo.aheadBehind(CommitsAheadBehind.of((int) (head.seq() - commonAncestorSeq), (int) (baseHead.seq() - commonAncestorSeq)));
                        }
                    } catch (NoSuchElementException e) {
                        // no common ancestor
                        refInfo.commonAncestor(NO_ANCESTOR);
                        if (opts.isComputeAheadBehind()) {
                            refInfo.aheadBehind(CommitsAheadBehind.of((int) head.seq(), (int) baseHead.seq()));
                        }
                    }
                } else {
                    refInfo.commonAncestor(NO_ANCESTOR);
                    if (opts.isComputeAheadBehind()) {
                        refInfo.aheadBehind(CommitsAheadBehind.of((int) head.seq(), 0));
                    }
                }
            }
        } else {
            refInfo.hash(NO_ANCESTOR);
        }
        return refInfo.build();
    }

    static <R> R emptyOrNotFound(Ref ref, R namedRefResult) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PaginationIterator<Commit> getCommits(Ref ref, boolean fetchAdditionalInfo) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentifiedContentKey> getIdentifiedKeys(Ref ref, Collection<ContentKey> keys) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PaginationIterator<KeyEntry> getKeys(Ref ref, String pagingToken, boolean withContent, KeyRestrictions keyRestrictions) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ContentKeyWithCommitOp {

        final StoreKey storeKey;

        final ContentKey key;

        final CommitOp commitOp;

        Content content;

        ContentKeyWithCommitOp(StoreKey storeKey, ContentKey key, CommitOp commitOp) {
            this.storeKey = storeKey;
            this.key = key;
            this.commitOp = commitOp;
        }
    }

    @Override
    public ContentResult getValue(Ref ref, ContentKey key, boolean returnNotFound) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ContentResult getValueNotFound(ContentKey key, boolean returnNotFound, StoreIndex<CommitOp> index) {
        if (returnNotFound) {
            IdentifiedContentKey identifiedKey = buildIdentifiedKey(key, index, null, null, x -> null);
            return contentResult(identifiedKey, null, null);
        }
        return null;
    }

    static IdentifiedContentKey buildIdentifiedKey(ContentKey key, StoreIndex<CommitOp> index, Content content, Function<List<String>, UUID> newContentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IdentifiedContentKey buildIdentifiedKey(ContentKey key, StoreIndex<CommitOp> index, int payload, UUID contentId, Function<List<String>, UUID> newContentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IdentifiedContentKey buildIdentifiedKey(ContentKey key, StoreIndex<CommitOp> index, Content.Type contentType, String contentId, Function<List<String>, UUID> newContentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<ContentKey, ContentResult> getValues(Ref ref, Collection<ContentKey> keys, boolean returnNotFound) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommitResult commit(@Nonnull BranchName branch, @Nonnull Optional<Hash> referenceHash, @Nonnull CommitMeta metadata, @Nonnull List<Operation> operations, @Nonnull CommitValidator validator, @Nonnull BiConsumer<ContentKey, String> addedContents) throws ReferenceNotFoundException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MergeResult merge(MergeOp mergeOp) throws ReferenceNotFoundException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransplantResult transplant(TransplantOp transplantOp) throws ReferenceNotFoundException, ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <R extends MergeTransplantResultBase> R mergeTransplantResponse(R mergeResult) throws MergeConflictException {
        if (!mergeResult.wasSuccessful()) {
            throw new MergeConflictException(String.format("The following keys have been changed in conflict: %s", mergeResult.getDetails().entrySet().stream().filter(e -> e.getValue().getConflict() != null).map(Map.Entry::getKey).sorted().map(key -> String.format("'%s'", key)).collect(Collectors.joining(", "))), mergeResult);
        }
        return mergeResult;
    }

    @Override
    public PaginationIterator<Diff> getDiffs(Ref from, Ref to, String pagingToken, KeyRestrictions keyRestrictions) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<RepositoryConfig> getRepositoryConfig(Set<RepositoryConfig.Type> repositoryConfigTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RepositoryConfig updateRepositoryConfig(RepositoryConfig repositoryConfig) throws ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
