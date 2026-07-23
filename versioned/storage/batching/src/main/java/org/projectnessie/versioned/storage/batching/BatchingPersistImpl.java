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
package org.projectnessie.versioned.storage.batching;

import static com.google.common.base.Preconditions.checkArgument;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.CloseableIterator;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.common.persist.ValidatingPersist;

final class BatchingPersistImpl implements BatchingPersist, ValidatingPersist {

    private final WriteBatching batching;

    private final Map<ObjId, Obj> pendingUpserts = new HashMap<>();

    private final Map<ObjId, Obj> pendingStores = new HashMap<>();

    private final ReentrantReadWriteLock lock;

    BatchingPersistImpl(WriteBatching batching) {
        checkArgument(batching.optimistic(), "Non-optimistic mode is not supported");
        this.batching = batching;
        this.lock = new ReentrantReadWriteLock();
    }

    @VisibleForTesting
    Map<ObjId, Obj> pendingUpserts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Map<ObjId, Obj> pendingStores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Persist delegate() {
        return batching.persist();
    }

    private void readLock() {
        lock.readLock().lock();
    }

    private void readUnlock() {
        lock.readLock().unlock();
    }

    private void writeUnlock() {
        lock.writeLock().unlock();
    }

    private void writeLock() {
        lock.writeLock().lock();
    }

    private void maybeFlush() {
        if (batching.batchSize() > 0) {
            if (pendingStores.size() > batching.batchSize() || pendingUpserts.size() > batching.batchSize()) {
                flush();
            }
        }
    }

    @Override
    public boolean storeObj(@Nonnull @javax.annotation.Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObj(@Nonnull @javax.annotation.Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public boolean[] storeObjs(@Nonnull @javax.annotation.Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObjs(@Nonnull @javax.annotation.Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Obj pendingObj(ObjId id) {
        Obj r = pendingUpserts.get(id);
        if (r == null) {
            r = pendingStores.get(id);
        }
        return r;
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull @javax.annotation.Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public ObjType fetchObjType(@Nonnull @javax.annotation.Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public <T extends Obj> T[] fetchTypedObjs(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Obj> ObjId[] fetchObjsPre(ObjId[] ids, T[] r, ObjId[] backendIds) {
        readLock();
        try {
            for (int i = 0; i < ids.length; i++) {
                ObjId id = ids[i];
                if (id == null) {
                    continue;
                }
                Obj o = pendingObj(id);
                if (o != null) {
                    @SuppressWarnings("unchecked")
                    T typed = (T) o;
                    r[i] = typed;
                } else {
                    if (backendIds == null) {
                        backendIds = new ObjId[ids.length];
                    }
                    backendIds[i] = id;
                }
            }
        } finally {
            readUnlock();
        }
        return backendIds;
    }

    private static <T extends Obj> T[] fetchObjsPost(T[] backendResult, T[] r) {
        for (int i = 0; i < backendResult.length; i++) {
            T o = backendResult[i];
            if (o != null) {
                r[i] = o;
            }
        }
        return r;
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObj(@Nonnull @javax.annotation.Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjs(@Nonnull @javax.annotation.Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteWithReferenced(@Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteConditional(@Nonnull UpdateableObj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hardObjectSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int effectiveIndexSegmentSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int effectiveIncrementalIndexSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public Reference addReference(@Nonnull @javax.annotation.Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public Reference markReferenceAsDeleted(@Nonnull @javax.annotation.Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull @javax.annotation.Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public Reference updateReferencePointer(@Nonnull @javax.annotation.Nonnull Reference reference, @Nonnull @javax.annotation.Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    @javax.annotation.Nullable
    public Reference fetchReference(@Nonnull @javax.annotation.Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    @javax.annotation.Nullable
    public Reference fetchReferenceForUpdate(@Nonnull @javax.annotation.Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public Reference[] fetchReferences(@Nonnull @javax.annotation.Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public Reference[] fetchReferencesForUpdate(@Nonnull @javax.annotation.Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @javax.annotation.Nonnull
    public CloseableIterator<Obj> scanAllObjects(@Nonnull @javax.annotation.Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCaching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
