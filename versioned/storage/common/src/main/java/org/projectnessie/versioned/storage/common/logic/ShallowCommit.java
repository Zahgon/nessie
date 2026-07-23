/*
 * Copyright (C) 2023 Dremio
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
package org.projectnessie.versioned.storage.common.logic;

import java.util.Arrays;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;

/**
 * For {@link MergeBase}, holds only some properties from {@link CommitObj} to reduce heap pressure.
 *
 * <p>Identifying the merge-base may require holding a lot of commits, so keeping only the needed
 * data should help reducing the heap pressure (think: {@link CommitObj#incrementalIndex()}.
 */
final class ShallowCommit {

    /**
     * Whether a commit is reachable via 'commit A'.
     */
    static final int COMMIT_A = 1;

    /**
     * Whether a commit is reachable via 'commit B'.
     */
    static final int COMMIT_B = 2;

    static final int CANDIDATE = 4;

    static final int RESULT = 8;

    static final int BOTH_COMMITS = COMMIT_A | COMMIT_B;

    static final int REACHABILITY_FLAGS = BOTH_COMMITS | CANDIDATE;

    static final int ALL_FLAGS = COMMIT_A | COMMIT_B | CANDIDATE | RESULT;

    private final ObjId id;

    private final ObjId[] parents;

    private final long seq;

    private int flags;

    ShallowCommit(ObjId id, ObjId[] parents, long seq) {
        this.id = id;
        this.parents = parents;
        this.seq = seq;
    }

    ObjId id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ObjId[] parents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long seq() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int flags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int reachabilityFlags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isCandidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isNotCandidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isAnyFlagSet(int flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCommitA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCommitB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clearCandidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean clearFlagsIfAnySet(int flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean setAllFlagsIfAnyMissing(int flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean setCandidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean setResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean clearResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
