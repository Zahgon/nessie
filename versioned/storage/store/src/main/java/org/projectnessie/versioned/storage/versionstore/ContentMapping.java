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
import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.storage.common.logic.Logics.indexesLogic;
import static org.projectnessie.versioned.storage.common.objtypes.ContentValueObj.contentValue;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.VALUE;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.keyToStoreKey;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.objIdToHash;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.storeKeyToKey;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.toCommitMeta;
import jakarta.annotation.Nonnull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.Operation.Delete;
import org.projectnessie.model.Operation.Put;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.Commit;
import org.projectnessie.versioned.ImmutableCommit;
import org.projectnessie.versioned.StoreWorker;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.indexes.StoreIndex;
import org.projectnessie.versioned.storage.common.indexes.StoreIndexElement;
import org.projectnessie.versioned.storage.common.indexes.StoreKey;
import org.projectnessie.versioned.storage.common.logic.IndexesLogic;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitOp;
import org.projectnessie.versioned.storage.common.objtypes.ContentValueObj;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.store.DefaultStoreWorker;

public final class ContentMapping {

    static final StoreWorker STORE_WORKER = DefaultStoreWorker.instance();

    private final Persist persist;

    public ContentMapping(Persist persist) {
        this.persist = persist;
    }

    @Nonnull
    public Content fetchContent(@Nonnull ObjId objId) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Map<ContentKey, Content> fetchContents(@Nonnull StoreIndex<CommitOp> index, @Nonnull Collection<ContentKey> keys) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<ContentKey, Content> fetchContentsDuplicateObjIds(StoreIndex<CommitOp> index, Collection<ContentKey> keys) throws ObjNotFoundException {
        Map<ObjId, List<ContentKey>> idsToKeys = newHashMapWithExpectedSize(keys.size());
        for (ContentKey key : keys) {
            ObjId valueObjId = valueObjIdByKey(key, index);
            if (valueObjId != null) {
                idsToKeys.computeIfAbsent(valueObjId, x -> new ArrayList<>()).add(key);
            }
        }
        ObjId[] ids = idsToKeys.keySet().toArray(new ObjId[0]);
        Obj[] objs = persist.fetchObjs(ids);
        Map<ContentKey, Content> r = newHashMapWithExpectedSize(ids.length);
        for (int i = 0; i < ids.length; i++) {
            Obj obj = objs[i];
            if (obj instanceof ContentValueObj contentValue) {
                Content content = valueToContent(contentValue);
                for (ContentKey key : idsToKeys.get(obj.id())) {
                    r.put(key, content);
                }
            }
        }
        return r;
    }

    private static ObjId valueObjIdByKey(ContentKey key, StoreIndex<CommitOp> index) {
        StoreKey storeKey = keyToStoreKey(key);
        StoreIndexElement<CommitOp> indexElement = index.get(storeKey);
        if (indexElement == null || !indexElement.content().action().exists()) {
            return null;
        }
        return requireNonNull(indexElement.content().value(), "Required value pointer is null");
    }

    private static Content valueToContent(ContentValueObj contentValue) {
        return STORE_WORKER.valueFromStore((byte) contentValue.payload(), contentValue.data());
    }

    @Nonnull
    public ContentValueObj buildContent(@Nonnull Content putValue, int payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Commit commitObjToCommit(boolean fetchAdditionalInfo, @Nonnull CommitObj commitObj) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Commit commitObjToCommit(boolean fetchAdditionalInfo, @Nonnull CommitObj commitObj, @Nonnull ObjId commitId) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
