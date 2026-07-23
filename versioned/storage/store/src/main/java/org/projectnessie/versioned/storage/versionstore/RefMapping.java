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
import static java.lang.String.format;
import static java.util.Arrays.asList;
import static java.util.concurrent.TimeUnit.MICROSECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.projectnessie.model.Conflict.conflict;
import static org.projectnessie.versioned.storage.common.logic.CommitLogQuery.commitLogQuery;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.referenceLogic;
import static org.projectnessie.versioned.storage.common.persist.ObjId.EMPTY_OBJ_ID;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.COMMIT_TIME;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.hashToObjId;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.headerValueToInstant;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.objIdToHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.storeKeyToKey;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.projectnessie.model.Conflict;
import org.projectnessie.model.Conflict.ConflictType;
import org.projectnessie.model.ContentKey;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.Ref;
import org.projectnessie.versioned.ReferenceAlreadyExistsException;
import org.projectnessie.versioned.ReferenceConflictException;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.RelativeCommitSpec;
import org.projectnessie.versioned.TagName;
import org.projectnessie.versioned.storage.common.exceptions.CommitConflictException;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.logic.CommitConflict;
import org.projectnessie.versioned.storage.common.logic.CommitLogic;
import org.projectnessie.versioned.storage.common.logic.PagedResult;
import org.projectnessie.versioned.storage.common.logic.ReferenceLogic;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;

/**
 * Maps {@link org.projectnessie.versioned.Ref} from and to {@link
 * org.projectnessie.versioned.storage.common.persist.Reference reference names}.
 */
public class RefMapping {

    public static final String REFS = "refs/";

    public static final String REFS_TAGS = REFS + "tags/";

    public static final String REFS_HEADS = REFS + "heads/";

    public static final Hash NO_ANCESTOR = objIdToHash(EMPTY_OBJ_ID);

    private final Persist persist;

    public RefMapping(Persist persist) {
        this.persist = persist;
    }

    public static ReferenceNotFoundException referenceNotFound(String ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException referenceNotFound(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceAlreadyExistsException referenceAlreadyExists(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException hashNotFound(NamedRef ref, Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException hashNotFound(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException objectNotFound(ObjId hash, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException objectNotFound(ObjNotFoundException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceNotFoundException referenceNotFound(ObjNotFoundException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceConflictException referenceConflictException(CommitConflictException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceConflictException referenceConflictException(List<CommitConflict> conflicts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Conflict commitConflictToConflict(CommitConflict conflict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceConflictException referenceConflictException(NamedRef ref, Hash expected, ObjId currentHeadCommit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void verifyExpectedHash(Hash referenceCurrentHead, NamedRef reference, Hash expectedHead) throws ReferenceConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static NamedRef referenceToNamedRef(@Nonnull Reference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static NamedRef referenceToNamedRef(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String namedRefToRefName(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String asTagName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String asBranchName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitObj resolveRefHead(@Nonnull Ref ref) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitObj resolveRefHeadForUpdate(@Nonnull NamedRef namedRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitObj resolveNamedRefHead(@Nonnull NamedRef namedRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitObj resolveNamedRefHead(@Nonnull Reference reference) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Reference resolveNamedRef(@Nonnull NamedRef namedRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Reference resolveNamedRefForUpdate(@Nonnull NamedRef namedRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Reference resolveNamedRef(@Nonnull String refName) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommitObj commitInChain(NamedRef namedRef, CommitObj startCommit, Optional<Hash> hashOnReference, List<RelativeCommitSpec> relativeLookups) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    CommitObj relativeSpec(CommitObj startCommit, List<RelativeCommitSpec> relativespecs) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static CommitObj findWithSmallerTimestamp(CommitObj startCommit, CommitLogic commitLogic, Instant timestampMillisEpoch) {
        if (createdTimestampMatches(startCommit, timestampMillisEpoch)) {
            return startCommit;
        }
        PagedResult<CommitObj, ObjId> log = commitLogic.commitLog(commitLogQuery(startCommit.directParent()));
        while (log.hasNext()) {
            CommitObj commit = log.next();
            if (createdTimestampMatches(commit, timestampMillisEpoch)) {
                return commit;
            }
        }
        return null;
    }

    @VisibleForTesting
    static boolean createdTimestampMatches(CommitObj commit, Instant timestampMillisEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static Instant commitCreatedTimestamp(CommitObj commit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static CommitObj findNthParent(CommitObj startCommit, CommitLogic commitLogic, int nthParent) throws ReferenceNotFoundException {
        ObjId id;
        if (nthParent == 1) {
            id = startCommit.directParent();
        } else {
            List<ObjId> secondaryParents = startCommit.secondaryParents();
            int secondary = nthParent - 2;
            if (secondaryParents.size() <= secondary) {
                return null;
            }
            id = secondaryParents.get(secondary);
        }
        try {
            return commitLogic.fetchCommit(id);
        } catch (ObjNotFoundException e) {
            throw referenceNotFound(e);
        }
    }

    @Nullable
    private static CommitObj findNthPredecessor(CommitObj startCommit, CommitLogic commitLogic, int nthPredecessor) throws ReferenceNotFoundException {
        PagedResult<ObjId, ObjId> log = commitLogic.commitIdLog(commitLogQuery(startCommit.directParent()));
        while (log.hasNext()) {
            ObjId id = log.next();
            if (--nthPredecessor == 0) {
                try {
                    return commitLogic.fetchCommit(id);
                } catch (ObjNotFoundException e) {
                    throw referenceNotFound(e);
                }
            }
        }
        return null;
    }

    public CommitObj commitInChain(ObjId commitId, ObjId verifyId) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
