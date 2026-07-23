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
package org.projectnessie.versioned.storage.rocksdb;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Collections.singleton;
import static org.projectnessie.versioned.storage.rocksdb.RocksDBBackend.keyPrefix;
import static org.projectnessie.versioned.storage.rocksdb.RocksDBBackend.rocksDbException;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeObjId;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeReference;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeReference;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.function.Predicate;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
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
import org.rocksdb.ColumnFamilyHandle;
import org.rocksdb.RocksDBException;
import org.rocksdb.RocksIterator;
import org.rocksdb.TransactionDB;

class RocksDBPersist implements Persist {

    private final RocksDBBackend backend;

    private final RocksDBRepo repo;

    private final StoreConfig config;

    private final ByteString keyPrefix;

    RocksDBPersist(RocksDBBackend backend, RocksDBRepo repo, StoreConfig config) {
        this.backend = backend;
        this.repo = repo;
        this.config = config;
        this.keyPrefix = keyPrefix(config.repositoryId());
    }

    private byte[] dbKey(ByteString key) {
        return keyPrefix.concat(key).toByteArray();
    }

    private byte[] dbKey(String key) {
        return dbKey(ByteString.copyFromUtf8(key));
    }

    private byte[] dbKey(ObjId id) {
        return dbKey(id.asBytes());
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

    private static void checkReference(Reference expected, TransactionDB db, ColumnFamilyHandle cf, byte[] key, boolean expectDeleted) throws RocksDBException, RefNotFoundException, RefConditionFailedException {
        byte[] existing = db.get(cf, key);
        if (existing == null) {
            throw new RefNotFoundException(expected);
        }
        Reference ref = deserializeReference(existing);
        if (ref.deleted() != expectDeleted || !ref.equals(expected)) {
            throw new RefConditionFailedException(ref);
        }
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
    @Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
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
    public boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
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

        private final TransactionDB db;

        private final ColumnFamilyHandle cf;

        private final RocksIterator iter;

        private boolean first = true;

        private byte[] lastKey;

        ScanAllObjectsIterator(Predicate<ObjType> filter) {
            this.filter = filter;
            RocksDBBackend b = backend;
            db = b.db();
            cf = b.objs();
            iter = db.newIterator(b.objs());
            iter.seekToFirst();
        }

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
