/*
 * Copyright (C) 2024 Dremio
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
package org.projectnessie.versioned.storage.cassandra2;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Collections.singleton;
import static java.util.Collections.singletonList;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Backend.unhandledException;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.ADD_REFERENCE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_ID;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_TYPE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_VALUE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_VERS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REPO_ID;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.DELETE_OBJ;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.DELETE_OBJ_CONDITIONAL;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.DELETE_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.EXPECTED_SUFFIX;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.FETCH_OBJ_TYPE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.FIND_OBJS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.FIND_REFERENCES;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.MARK_REFERENCE_AS_DELETED;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.MAX_CONCURRENT_STORES;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.PURGE_REFERENCE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.SCAN_OBJS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.STORE_OBJ;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.UPDATE_OBJ;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.UPDATE_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.UPDATE_REFERENCE_POINTER;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.UPSERT_OBJ;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Serde.deserializeObjId;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Serde.serializeObjId;
import static org.projectnessie.versioned.storage.common.persist.ObjTypes.objTypeByName;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializePreviousPointers;
import com.datastax.oss.driver.api.core.DriverException;
import com.datastax.oss.driver.api.core.cql.AsyncResultSet;
import com.datastax.oss.driver.api.core.cql.BoundStatement;
import com.datastax.oss.driver.api.core.cql.BoundStatementBuilder;
import com.datastax.oss.driver.api.core.cql.Row;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.projectnessie.versioned.storage.cassandra2.Cassandra2Backend.BatchedQuery;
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
import org.projectnessie.versioned.storage.serialize.ProtoSerialization;

public class Cassandra2Persist implements Persist {

    private final Cassandra2Backend backend;

    private final StoreConfig config;

    Cassandra2Persist(Cassandra2Backend backend, StoreConfig config) {
        this.backend = backend;
        this.config = config;
    }

    @Nonnull
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference addReference(@Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference markReferenceAsDeleted(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    @Override
    @Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public ObjType fetchObjType(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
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

    @Nonnull
    private boolean[] persistObjs(@Nonnull Obj[] objs, long referenced, boolean upsert) throws ObjTooLargeException {
        AtomicIntegerArray results = new AtomicIntegerArray(objs.length);
        persistObjsWrite(objs, referenced, upsert, results);
        int l = results.length();
        boolean[] array = new boolean[l];
        List<ObjId> updateReferenced = new ArrayList<>();
        for (int i = 0; i < l; i++) {
            switch(results.get(i)) {
                case 0 ->
                    {
                    }
                case 1 ->
                    array[i] = true;
                case 2 ->
                    updateReferenced.add(objs[i].id());
                default ->
                    throw new IllegalStateException();
            }
        }
        if (!updateReferenced.isEmpty()) {
            persistObjsUpdateReferenced(referenced, updateReferenced);
        }
        return array;
    }

    private void persistObjsWrite(Obj[] objs, long referenced, boolean upsert, AtomicIntegerArray results) throws ObjTooLargeException {
        try (LimitedConcurrentRequests requests = new LimitedConcurrentRequests(MAX_CONCURRENT_STORES)) {
            for (int i = 0; i < objs.length; i++) {
                Obj o = objs[i];
                if (o != null) {
                    int idx = i;
                    CompletionStage<?> cs = writeSingleObj(o, referenced, upsert, false, backend::executeAsync).handle((resultSet, e) -> {
                        if (e != null) {
                            if (e instanceof DriverException driverException) {
                                throw unhandledException(driverException);
                            }
                            if (e instanceof RuntimeException re) {
                                throw re;
                            }
                            throw new RuntimeException(e);
                        }
                        if (resultSet.wasApplied()) {
                            results.set(idx, 1);
                        } else {
                            results.set(idx, 2);
                        }
                        return null;
                    });
                    requests.submitted(cs);
                }
            }
        } catch (DriverException e) {
            throw unhandledException(e);
        }
    }

    private void persistObjsUpdateReferenced(long referenced, List<ObjId> updateReferenced) {
        try (LimitedConcurrentRequests requests = new LimitedConcurrentRequests(MAX_CONCURRENT_STORES)) {
            for (ObjId id : updateReferenced) {
                CompletionStage<?> cs = updateSingleReferenced(id, referenced, backend::executeAsync).handle((resultSet, e) -> {
                    if (e != null) {
                        if (e instanceof DriverException driverException) {
                            throw unhandledException(driverException);
                        }
                        if (e instanceof RuntimeException re) {
                            throw re;
                        }
                        throw new RuntimeException(e);
                    }
                    return null;
                });
                requests.submitted(cs);
            }
        } catch (DriverException e) {
            throw unhandledException(e);
        }
    }

    private <R> R updateSingleReferenced(ObjId id, long referenced, WriteSingleObj<R> consumer) {
        BoundStatementBuilder stmt = backend.newBoundStatementBuilder(UPDATE_OBJ_REFERENCED, false).setString(COL_REPO_ID.name(), config.repositoryId()).setByteBuffer(COL_OBJ_ID.name(), serializeObjId(id)).setLong(COL_OBJ_REFERENCED.name(), referenced);
        return consumer.apply(stmt.build());
    }

    @FunctionalInterface
    private interface WriteSingleObj<R> {

        R apply(BoundStatement stmt);
    }

    private <R> R writeSingleObj(@Nonnull Obj obj, long referenced, boolean upsert, boolean ignoreSoftSizeRestrictions, WriteSingleObj<R> consumer) throws ObjTooLargeException {
        ObjId id = obj.id();
        ObjType type = obj.type();
        String versionToken = UpdateableObj.extractVersionToken(obj).orElse(null);
        int incrementalIndexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIncrementalIndexSizeLimit();
        int indexSegmentSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIndexSegmentSizeLimit();
        byte[] serialized = ProtoSerialization.serializeObj(obj, incrementalIndexSizeLimit, indexSegmentSizeLimit, false);
        BoundStatementBuilder stmt = backend.newBoundStatementBuilder(upsert ? UPSERT_OBJ : STORE_OBJ, upsert).setString(COL_REPO_ID.name(), config.repositoryId()).setByteBuffer(COL_OBJ_ID.name(), serializeObjId(id)).setString(COL_OBJ_TYPE.name(), type.shortName()).setString(COL_OBJ_VERS.name(), versionToken).setByteBuffer(COL_OBJ_VALUE.name(), ByteBuffer.wrap(serialized));
        if (obj.referenced() != -1L) {
            // -1 is a sentinel for AbstractBasePersistTests.deleteWithReferenced()
            stmt = stmt.setLong(COL_OBJ_REFERENCED.name(), referenced);
        } else {
            stmt = stmt.setToNull(COL_OBJ_REFERENCED.name());
        }
        return consumer.apply(stmt.build());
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
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class ScanAllObjectsIterator extends AbstractIterator<Obj> implements CloseableIterator<Obj> {

        private final Iterator<Row> rs;

        private final Predicate<ObjType> returnedObjTypes;

        ScanAllObjectsIterator(Set<ObjType> returnedObjTypes) {
            this.returnedObjTypes = returnedObjTypes.isEmpty() ? x -> true : returnedObjTypes::contains;
            BoundStatement stmt = backend.buildStatement(SCAN_OBJS, true, config.repositoryId());
            rs = backend.execute(stmt).iterator();
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        @Override
        protected Obj computeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
