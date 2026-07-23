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
package org.projectnessie.versioned.storage.jdbc2;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Arrays.stream;
import static org.projectnessie.versioned.storage.common.persist.ObjTypes.objTypeByName;
import static org.projectnessie.versioned.storage.common.util.Closing.closeMultiple;
import static org.projectnessie.versioned.storage.jdbc2.Jdbc2Serde.deserializeObjId;
import static org.projectnessie.versioned.storage.jdbc2.Jdbc2Serde.serializeObjId;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.ADD_REFERENCE;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.COL_OBJ_ID;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.COL_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.COL_OBJ_VALUE;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.COL_OBJ_VERS;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.DELETE_OBJ;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.DELETE_OBJ_CONDITIONAL;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.DELETE_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.DELETE_OBJ_REFERENCED_NULL;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.FETCH_OBJ_TYPE;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.FIND_OBJS;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.FIND_OBJS_TYPED;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.FIND_REFERENCES;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.MARK_REFERENCE_AS_DELETED;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.MAX_BATCH_SIZE;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.PURGE_REFERENCE;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.REFS_CREATED_AT_COND;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.REFS_EXTENDED_INFO_COND;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.SCAN_OBJS;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.SCAN_OBJS_ALL;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.STORE_OBJ;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.UPDATE_OBJS_REFERENCED;
import static org.projectnessie.versioned.storage.jdbc2.SqlConstants.UPDATE_REFERENCE_POINTER;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializePreviousPointers;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import org.agrona.collections.Hashing;
import org.agrona.collections.Int2IntHashMap;
import org.agrona.collections.Object2IntHashMap;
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

@SuppressWarnings({ "SqlDialectInspection", "SqlNoDataSourceInspection" })
abstract class AbstractJdbc2Persist implements Persist {

    private final StoreConfig config;

    private final DatabaseSpecific databaseSpecific;

    private final int fetchSize;

    AbstractJdbc2Persist(DatabaseSpecific databaseSpecific, int fetchSize, StoreConfig config) {
        this.config = config;
        this.fetchSize = fetchSize;
        this.databaseSpecific = databaseSpecific;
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

    protected final Reference findReference(@Nonnull Connection conn, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final Reference[] findReferences(@Nonnull Connection conn, @Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final Reference addReference(@Nonnull Connection conn, @Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final Reference markReferenceAsDeleted(@Nonnull Connection conn, @Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void purgeReference(@Nonnull Connection conn, @Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final Reference updateReferencePointer(@Nonnull Connection conn, @Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String referencesDml(String sql, Reference reference) {
        String createdAtCond = reference.createdAtMicros() != 0L ? "=?" : " IS NULL";
        String extendedInfoCond = reference.extendedInfoObj() != null ? "=?" : " IS NULL";
        return sql.replace(REFS_CREATED_AT_COND, createdAtCond).replace(REFS_EXTENDED_INFO_COND, extendedInfoCond);
    }

    protected <T extends Obj> T fetchTypedObj(Connection conn, ObjId id, ObjType type, Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjType fetchObjType(@Nonnull Connection conn, @Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull Connection conn, @Nonnull ObjId[] ids, ObjType type, Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Obj deserializeObj(ResultSet rs) throws SQLException {
        ObjId id = deserializeObjId(rs, COL_OBJ_ID);
        String versionToken = rs.getString(COL_OBJ_VERS);
        byte[] serialized = rs.getBytes(COL_OBJ_VALUE);
        long referenced = rs.getLong(COL_OBJ_REFERENCED);
        if (rs.wasNull()) {
            referenced = -1;
        }
        return ProtoSerialization.deserializeObj(id, referenced, serialized, versionToken);
    }

    protected final boolean storeObj(@Nonnull Connection conn, @Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected final boolean[] storeObjs(@Nonnull Connection conn, @Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Void updateObj(@Nonnull Connection conn, @Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Void updateObjs(@Nonnull Connection conn, @Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean deleteWithReferenced(@Nonnull Connection conn, @Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean deleteConditional(@Nonnull Connection conn, @Nonnull UpdateableObj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean updateConditional(@Nonnull Connection conn, @Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private boolean[] upsertObjs(@Nonnull Connection conn, @Nonnull Obj[] objs, boolean ignoreSoftSizeRestrictions, boolean insert) throws ObjTooLargeException {
        if (!insert) {
            // Sadly an INSERT INTO ... ON CONFLICT DO UPDATE SET ... does not work with parameters in the
            // UPDATE SET clause. Since the JDBC connection is configured with auto-commit=false, we can
            // just DELETE the updates to be upserted and INSERT them again.
            deleteObjs(conn, stream(objs).map(obj -> obj == null ? null : obj.id()).toArray(ObjId[]::new));
        }
        boolean[] r = new boolean[objs.length];
        List<ObjId> updateReferenced = new ArrayList<>();
        upsertObjsWrite(conn, objs, ignoreSoftSizeRestrictions, r, updateReferenced);
        if (!updateReferenced.isEmpty()) {
            upsertObjsReferenced(conn, updateReferenced);
        }
        return r;
    }

    private void upsertObjsWrite(Connection conn, Obj[] objs, boolean ignoreSoftSizeRestrictions, boolean[] r, List<ObjId> updateReferenced) throws ObjTooLargeException {
        try (PreparedStatement ps = conn.prepareStatement(databaseSpecific.wrapInsert(STORE_OBJ))) {
            Int2IntHashMap batchIndexToObjIndex = new Int2IntHashMap(objs.length * 2, Hashing.DEFAULT_LOAD_FACTOR, -1);
            Consumer<int[]> batchResultHandler = updated -> {
                for (int i = 0; i < updated.length; i++) {
                    int objIndex = batchIndexToObjIndex.get(i);
                    if (updated[i] == 1) {
                        r[objIndex] = true;
                    } else if (updated[i] != 0) {
                        throw new IllegalStateException("driver returned unexpected value for a batch update: " + updated[i]);
                    } else {
                        updateReferenced.add(objs[objIndex].id());
                    }
                }
            };
            long referenced = config.currentTimeMicros();
            int batchIndex = 0;
            for (int i = 0; i < objs.length; i++) {
                Obj obj = objs[i];
                if (obj == null) {
                    continue;
                }
                ObjId id = obj.id();
                ObjType type = obj.type();
                int incrementalIndexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIncrementalIndexSizeLimit();
                int indexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIndexSegmentSizeLimit();
                checkArgument(id != null, "Obj to store must have a non-null ID");
                // INSERT INTO objs2 (repo, obj_id, obj_type, obj_vers, obj_value) VALUES (?, ?, ?, ?, ?) ON
                // CONFLICT DO NOTHING
                ps.setString(1, config.repositoryId());
                serializeObjId(ps, 2, id, databaseSpecific);
                ps.setString(3, type.shortName());
                Optional<String> versionToken = UpdateableObj.extractVersionToken(obj);
                if (versionToken.isPresent()) {
                    ps.setString(4, versionToken.get());
                } else {
                    ps.setNull(4, Types.VARCHAR);
                }
                byte[] serialized = serializeObj(obj, incrementalIndexSizeLimit, indexSizeLimit, false);
                ps.setBytes(5, serialized);
                if (obj.referenced() == -1L) {
                    // -1 is a sentinel for AbstractBasePersistTests.deleteWithReferenced()
                    ps.setNull(6, Types.BIGINT);
                } else {
                    ps.setLong(6, referenced);
                }
                batchIndexToObjIndex.put(batchIndex++, i);
                ps.addBatch();
                if (batchIndex == MAX_BATCH_SIZE) {
                    batchIndex = 0;
                    batchResultHandler.accept(ps.executeBatch());
                }
            }
            if (batchIndex > 0) {
                batchResultHandler.accept(ps.executeBatch());
            }
        } catch (SQLException e) {
            if (databaseSpecific.isConstraintViolation(e)) {
                throw new UnsupportedOperationException("The database should support a functionality like PostgreSQL's " + "'ON CONFLICT DO NOTHING' for INSERT statements. For H2, enable the " + "PostgreSQL Compatibility Mode.");
            }
            throw unhandledSQLException(e);
        }
    }

    private void upsertObjsReferenced(Connection conn, List<ObjId> updateReferenced) {
        try (PreparedStatement ps = conn.prepareStatement(UPDATE_OBJS_REFERENCED)) {
            long referenced = config.currentTimeMicros();
            int batchIndex = 0;
            for (ObjId id : updateReferenced) {
                ps.setLong(1, referenced);
                ps.setString(2, config.repositoryId());
                serializeObjId(ps, 3, id, databaseSpecific);
                ps.addBatch();
                if (batchIndex++ == MAX_BATCH_SIZE) {
                    batchIndex = 0;
                    ps.executeBatch();
                }
            }
            if (batchIndex > 0) {
                ps.executeBatch();
            }
        } catch (SQLException e) {
            throw unhandledSQLException(e);
        }
    }

    protected final void deleteObj(@Nonnull Connection conn, @Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void deleteObjs(@Nonnull Connection conn, @Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CloseableIterator<Obj> scanAllObjects(Connection conn, Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static String sqlSelectMultiple(String sql, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface ThrowingConsumer<T> {

        void accept(T t) throws SQLException;
    }

    private static String scanSql(Set<ObjType> returnedObjTypes) {
        if (returnedObjTypes.isEmpty()) {
            return SCAN_OBJS_ALL;
        }
        return sqlSelectMultiple(SCAN_OBJS, returnedObjTypes.size());
    }

    private class ScanAllObjectsIterator extends ResultSetIterator<Obj> {

        ScanAllObjectsIterator(Connection conn, Set<ObjType> returnedObjTypes) {
            super(conn, scanSql(returnedObjTypes), ps -> {
                int idx = 1;
                ps.setString(idx++, config.repositoryId());
                if (!returnedObjTypes.isEmpty()) {
                    for (ObjType returnedObjType : returnedObjTypes) {
                        ps.setString(idx++, returnedObjType.shortName());
                    }
                }
            });
        }

        @Override
        Obj mapToObj(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private abstract class ResultSetIterator<R> extends AbstractIterator<R> implements CloseableIterator<R> {

        private final Connection conn;

        private final PreparedStatement ps;

        private final ResultSet rs;

        @SuppressWarnings("SqlSourceToSinkFlow")
        ResultSetIterator(Connection conn, String sql, ThrowingConsumer<PreparedStatement> preparer) {
            this.conn = conn;
            try {
                ps = conn.prepareStatement(sql);
                ps.setFetchSize(fetchSize);
                preparer.accept(ps);
                rs = ps.executeQuery();
                rs.setFetchSize(fetchSize);
            } catch (SQLException e) {
                try {
                    close();
                } catch (Exception ex) {
                    e.addSuppressed(ex);
                }
                throw new RuntimeException(e);
            }
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        @Override
        protected R computeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract R mapToObj(ResultSet rs) throws SQLException;
    }

    protected RuntimeException unhandledSQLException(SQLException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
