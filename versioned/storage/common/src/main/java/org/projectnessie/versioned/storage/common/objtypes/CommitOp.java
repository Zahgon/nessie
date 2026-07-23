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
package org.projectnessie.versioned.storage.common.objtypes;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.versioned.storage.common.persist.ObjId.deserializeObjId;
import static org.projectnessie.versioned.storage.common.persist.ObjId.skipObjId;
import static org.projectnessie.versioned.storage.common.util.Ser.putVarInt;
import static org.projectnessie.versioned.storage.common.util.Ser.readVarInt;
import static org.projectnessie.versioned.storage.common.util.Ser.skipVarInt;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.UUID;
import org.immutables.value.Value;
import org.projectnessie.versioned.storage.common.indexes.ElementSerializer;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.persist.ObjId;

/**
 * Represents an operation for a {@link StoreKey key} in a {@link StoreIndex store index}.
 */
@Value.Immutable
public interface CommitOp {

    @Value.Parameter(order = 1)
    Action action();

    @Value.Parameter(order = 2)
    int payload();

    @Value.Parameter(order = 3)
    @Nullable
    ObjId value();

    // Note: the content-ID from legacy, imported Nessie repositories could theoretically been
    // any string value. If it's a UUID, use it, otherwise ignore it down the road.
    @Value.Parameter(order = 4)
    @Nullable
    UUID contentId();

    static CommitOp commitOp(@Nonnull Action action, int payload, @Nullable ObjId value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CommitOp commitOp(@Nonnull Action action, int payload, @Nullable ObjId value, @Nullable UUID contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ElementSerializer<CommitOp> COMMIT_OP_SERIALIZER = new CommitEntrySerializer();

    /**
     * Commit-op actions declare whether a particular key/value was added or removed in the current
     * commit, whether a key/value was added or removed in a previous commit or whether it is just
     * present.
     *
     * <p>See the description of {@link CommitObj} for details.
     *
     * <p>Note: these actions do <em>not</em> map 1:1 to the put/delete operations in Nessie commits.
     */
    enum Action {

        /**
         * Placeholder for actions in {@link CommitObj#referenceIndex() full indexes}.
         */
        NONE('N', true, false),
        /**
         * "Add key" action added in the current commit.
         */
        ADD('A', true, true),
        /**
         * "Remove key" action added in the current commit.
         */
        REMOVE('R', false, true),
        /**
         * "Add key" action added in a previous commit, used to mark {@link #ADD} actions from previous
         * commits in the {@link CommitObj#incrementalIndex() incremental index}.
         */
        INCREMENTAL_ADD('a', true, false),
        /**
         * "Delete key" action added in a previous commit, used to mark {@link #REMOVE} actions from
         * previous commits in the {@link CommitObj#incrementalIndex() incremental index}.
         */
        INCREMENTAL_REMOVE('r', false, false);

        public static Action fromValue(char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final char value;

        private final boolean exists;

        private final boolean currentCommit;

        Action(char value, boolean exists, boolean currentCommit) {
            this.value = value;
            this.exists = exists;
            this.currentCommit = currentCommit;
        }

        public char value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean exists() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean currentCommit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class CommitEntrySerializer implements ElementSerializer<CommitOp> {

        @Override
        public int serializedSize(CommitOp value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer serialize(CommitOp value, ByteBuffer target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CommitOp deserialize(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void skip(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static UUID contentIdMaybe(String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
