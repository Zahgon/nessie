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
package org.projectnessie.versioned.storage.inmemory;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Collections.singleton;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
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
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.common.persist.ValidatingPersist;

class InmemoryPersist implements ValidatingPersist {

    private final InmemoryBackend inmemory;

    private final StoreConfig config;

    InmemoryPersist(InmemoryBackend inmemory, StoreConfig config) {
        this.inmemory = inmemory;
        this.config = config;
    }

    private String compositeKeyRepo() {
        return InmemoryBackend.compositeKeyRepo(config.repositoryId());
    }

    private String compositeKey(String id) {
        checkArgument(!id.isEmpty());
        return config.repositoryId() + ':' + id;
    }

    private String compositeKey(ObjId id) {
        return compositeKey(id.toString());
    }

    @Nonnull
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    @Nonnull
    @Override
    public Obj fetchObj(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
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
    public void deleteObj(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjs(@Nonnull ObjId[] ids) {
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

    private boolean updateDeleteConditional(UpdateableObj expected, UpdateableObj newValue) {
        AtomicBoolean result = new AtomicBoolean();
        inmemory.objects.compute(compositeKey(expected.id()), (k, v) -> {
            if (v == null) {
                // not present
                return null;
            } else {
                if (!v.type().equals(expected.type())) {
                    // another object type - don't touch
                    return v;
                }
                UpdateableObj uv = (UpdateableObj) v;
                if (!uv.versionToken().equals(expected.versionToken())) {
                    // different version - don't touch
                    return v;
                }
                // same version-token --> update
                result.set(true);
                return newValue != null ? newValue.withReferenced(config.currentTimeMicros()) : null;
            }
        });
        return result.get();
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class ScanAllObjectsIterator extends AbstractIterator<Obj> implements CloseableIterator<Obj> {

        private final Predicate<ObjType> filter;

        ScanAllObjectsIterator(Predicate<ObjType> filter) {
            this.filter = filter;
        }

        final String prefix = compositeKeyRepo();

        final Iterator<Map.Entry<String, Obj>> iter = inmemory.objects.entrySet().iterator();

        @Override
        protected Obj computeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
