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

import static com.google.common.base.Preconditions.checkState;
import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations.unsafeWrap;
import static org.projectnessie.versioned.storage.common.logic.CreateCommit.Add.commitAdd;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.logic.Logics.indexesLogic;
import static org.projectnessie.versioned.storage.common.objtypes.CommitHeaders.EMPTY_COMMIT_HEADERS;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.STRING;
import static org.projectnessie.versioned.storage.common.objtypes.StringObj.stringData;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.function.Consumer;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.exceptions.CommitConflictException;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreIndexElement;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.objtypes.Compression;
import org.projectnessie.versioned.storage.common.objtypes.StringObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;

final class StringLogicImpl implements StringLogic {

    private final Persist persist;

    StringLogicImpl(Persist persist) {
        this.persist = persist;
    }

    @Override
    public StringValue fetchString(ObjId stringObjId) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringValue fetchString(StringObj stringObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringObj updateString(StringValue previousValue, String contentType, byte[] stringValueUtf8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringObj updateString(StringValue previousValue, String contentType, String stringValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringValue updateStringOnRef(Reference reference, StoreKey storeKey, Consumer<CreateCommit.Builder> commitEnhancer, String contentType, byte[] stringValueUtf8) throws ObjNotFoundException, CommitConflictException, RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class StringValueHolder implements StringValue {

        final StringObj obj;

        StringValueHolder(StringObj obj) {
            this.obj = obj;
        }

        @Override
        public String contentType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String completeValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ObjId objId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
