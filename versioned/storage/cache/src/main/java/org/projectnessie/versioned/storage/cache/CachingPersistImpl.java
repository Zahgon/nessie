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
package org.projectnessie.versioned.storage.cache;

import static org.projectnessie.versioned.storage.cache.CacheBackend.NON_EXISTENT_REFERENCE_SENTINEL;
import static org.projectnessie.versioned.storage.cache.CacheBackend.NOT_FOUND_OBJ_SENTINEL;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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

class CachingPersistImpl implements Persist {

    final Persist persist;

    final ObjCache cache;

    CachingPersistImpl(Persist persist, ObjCache cache) {
        this.persist = persist;
        this.cache = cache;
    }

    @Override
    @Nonnull
    @SuppressWarnings("ReferenceEquality")
    public Obj fetchObj(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("ReferenceEquality")
    public Obj getImmediate(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @SuppressWarnings("ReferenceEquality")
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    @SuppressWarnings("ReferenceEquality")
    public ObjType fetchObjType(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Obj[] fetchObjs(@Nonnull ObjId[] ids) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public <T extends Obj> T[] fetchTypedObjs(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    private <T extends Obj> ObjId[] fetchObjsPre(ObjId[] ids, T[] r, ObjType type, @SuppressWarnings("unused") @Nonnull Class<T> typeClass) {
        ObjId[] backendIds = null;
        for (int i = 0; i < ids.length; i++) {
            ObjId id = ids[i];
            if (id == null) {
                continue;
            }
            Obj o = cache.get(id);
            if (o != null) {
                if (o != NOT_FOUND_OBJ_SENTINEL && (type == null || type.equals(o.type()))) {
                    @SuppressWarnings("unchecked")
                    T typed = (T) o;
                    r[i] = typed;
                }
            } else {
                if (backendIds == null) {
                    backendIds = new ObjId[ids.length];
                }
                backendIds[i] = id;
            }
        }
        return backendIds;
    }

    private <T extends Obj> T[] fetchObjsPost(ObjId[] backendIds, T[] backendResult, T[] r, ObjType type) {
        for (int i = 0; i < backendResult.length; i++) {
            ObjId id = backendIds[i];
            if (id != null) {
                T o = backendResult[i];
                if (o != null) {
                    r[i] = o;
                    cache.putLocal(o);
                } else {
                    cache.putReferenceNegative(id, type);
                }
            }
        }
        return r;
    }

    @Override
    @Nonnull
    public Obj[] fetchObjsIfExist(@Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObj(@Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObj(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjs(@Nonnull ObjId[] ids) {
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
    public boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // plain delegates...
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
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // References
    @Override
    @Nonnull
    public Reference addReference(@Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference markReferenceAsDeleted(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference fetchReferenceForUpdate(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    private Reference fetchReferenceInternal(@Nonnull String name, boolean bypassCache) {
        Reference r = null;
        if (!bypassCache) {
            r = cache.getReference(name);
            if (r == NON_EXISTENT_REFERENCE_SENTINEL) {
                return null;
            }
        }
        if (r == null) {
            r = persist.fetchReferenceForUpdate(name);
            if (r == null) {
                cache.putReferenceNegative(name);
            } else {
                cache.putReferenceLocal(r);
            }
        }
        return r;
    }

    @Override
    @Nonnull
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference[] fetchReferencesForUpdate(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    private Reference[] fetchReferencesInternal(@Nonnull String[] names, boolean bypassCache) {
        Reference[] r = new Reference[names.length];
        String[] backend = null;
        if (!bypassCache) {
            for (int i = 0; i < names.length; i++) {
                String name = names[i];
                if (name != null) {
                    Reference cr = cache.getReference(name);
                    if (cr != null) {
                        if (cr != NON_EXISTENT_REFERENCE_SENTINEL) {
                            r[i] = cr;
                        }
                    } else {
                        if (backend == null) {
                            backend = new String[names.length];
                        }
                        backend[i] = name;
                    }
                }
            }
        } else {
            backend = names;
        }
        if (backend != null) {
            Reference[] br = persist.fetchReferencesForUpdate(backend);
            for (int i = 0; i < br.length; i++) {
                String name = backend[i];
                if (name != null) {
                    Reference ref = br[i];
                    if (ref != null) {
                        r[i] = ref;
                        cache.putReferenceLocal(ref);
                    } else {
                        cache.putReferenceNegative(name);
                    }
                }
            }
        }
        return r;
    }

    @Override
    public boolean isCaching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
