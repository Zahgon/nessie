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
package org.projectnessie.versioned.storage.bigtable;

import static com.google.cloud.bigtable.data.v2.models.Filters.FILTERS;
import static com.google.common.base.Preconditions.checkArgument;
import static com.google.protobuf.ByteString.copyFromUtf8;
import static com.google.protobuf.UnsafeByteOperations.unsafeWrap;
import static java.util.Collections.singleton;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.CELL_TIMESTAMP;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.DEFAULT_BULK_READ_TIMEOUT;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.FAMILY_OBJS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.FAMILY_REFS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.MAX_PARALLEL_READS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_OBJS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_OBJS_OR_VERS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_OBJ_TYPE;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_OBJ_VERS;
import static org.projectnessie.versioned.storage.bigtable.BigTableConstants.QUALIFIER_REFS;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromByteBuffer;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeReference;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeReference;
import com.google.api.core.ApiFuture;
import com.google.api.core.ApiFutures;
import com.google.api.gax.batching.Batcher;
import com.google.api.gax.rpc.AbortedException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.DeadlineExceededException;
import com.google.api.gax.rpc.UnknownException;
import com.google.api.gax.rpc.WatchdogTimeoutException;
import com.google.cloud.bigtable.data.v2.models.ConditionalRowMutation;
import com.google.cloud.bigtable.data.v2.models.Filters;
import com.google.cloud.bigtable.data.v2.models.Filters.Filter;
import com.google.cloud.bigtable.data.v2.models.Mutation;
import com.google.cloud.bigtable.data.v2.models.MutationApi;
import com.google.cloud.bigtable.data.v2.models.Query;
import com.google.cloud.bigtable.data.v2.models.Row;
import com.google.cloud.bigtable.data.v2.models.RowCell;
import com.google.cloud.bigtable.data.v2.models.RowMutation;
import com.google.cloud.bigtable.data.v2.models.RowMutationEntry;
import com.google.cloud.bigtable.data.v2.models.TableId;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableMap;
import com.google.protobuf.ByteString;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import java.util.function.Function;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.UnknownOperationResultException;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.CloseableIterator;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.ObjTypes;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;

public class BigTablePersist implements Persist {

    private final BigTableBackend backend;

    private final StoreConfig config;

    private final ByteString keyPrefix;

    private final long apiTimeoutMillis;

    BigTablePersist(BigTableBackend backend, StoreConfig config) {
        this.backend = backend;
        this.config = config;
        this.keyPrefix = copyFromUtf8(config.repositoryId() + ':');
        this.apiTimeoutMillis = backend.config().totalApiTimeout().orElse(DEFAULT_BULK_READ_TIMEOUT).toMillis();
    }

    static RuntimeException apiException(ApiException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ByteString dbKey(ByteString key) {
        return keyPrefix.concat(key);
    }

    private ByteString dbKey(String key) {
        return dbKey(copyFromUtf8(key));
    }

    private ByteString dbKey(ObjId id) {
        return dbKey(unsafeWrap(id.asByteArray()));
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
    @Nonnull
    public Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static Mutation refsMutation(@Nonnull Reference reference) {
        return Mutation.create().setCell(FAMILY_REFS, QUALIFIER_REFS, // Note: must use a constant timestamp, otherwise BigTable will pile up historic values,
        // which would also break our CAS conditions, because historic values could match.
        CELL_TIMESTAMP, unsafeWrap(serializeReference(reference)));
    }

    @Nonnull
    private static Filters.ChainFilter refsValueFilter(Reference expected) {
        return FILTERS.chain().filter(FILTERS.family().exactMatch(FAMILY_REFS)).filter(FILTERS.qualifier().exactMatch(QUALIFIER_REFS)).filter(FILTERS.value().exactMatch(unsafeWrap(serializeReference(expected))));
    }

    private void casReferenceAndThrow(@Nonnull Reference reference, ByteString key, Reference expected, Mutation mutation) throws RefConditionFailedException, RefNotFoundException {
        if (!casReference(key, refsValueFilter(expected), mutation)) {
            Reference r = fetchReference(reference.name());
            if (r != null) {
                throw new RefConditionFailedException(r);
            } else {
                throw new RefNotFoundException(reference);
            }
        }
    }

    private Boolean casReference(ByteString key, Filter condition, Mutation mutation) {
        return backend.client().checkAndMutateRow(ConditionalRowMutation.create(backend.tableRefsId, key).condition(condition).then(mutation));
    }

    private static Reference referenceFromRow(Row row) {
        List<RowCell> cells = row.getCells(FAMILY_REFS);
        for (RowCell cell : cells) {
            if (cell.getQualifier().equals(QUALIFIER_REFS)) {
                return deserializeReference(cell.getValue().toByteArray());
            }
        }
        throw new IllegalStateException("Row has no CF " + FAMILY_REFS);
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

    private static final Map<ObjType, ByteString> OBJ_TYPE_VALUES = ObjTypes.allObjTypes().stream().collect(ImmutableMap.toImmutableMap(Function.identity(), (ObjType type) -> copyFromUtf8(type.name())));

    @Nonnull
    private ConditionalRowMutation mutationForStoreObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        checkArgument(obj.id() != null, "Obj to store must have a non-null ID");
        ByteString key = dbKey(obj.id());
        long referenced = config.currentTimeMicros();
        Mutation mutation = objectWriteMutation(obj, referenced, ignoreSoftSizeRestrictions);
        Filter condition = FILTERS.chain().filter(FILTERS.key().exactMatch(key)).filter(FILTERS.family().exactMatch(FAMILY_OBJS)).filter(FILTERS.qualifier().exactMatch(QUALIFIER_OBJS));
        return ConditionalRowMutation.create(backend.tableObjsId, key).condition(condition).// if the row already exists, just update the 'referenced' attribute
        then(Mutation.create().setCell(FAMILY_OBJS, QUALIFIER_OBJ_REFERENCED, CELL_TIMESTAMP, copyFromUtf8(Long.toString(referenced)))).// otherwise store the entire row
        otherwise(mutation);
    }

    @Nonnull
    private RowMutation mutationForUpdateReferenced(@Nonnull ObjId id, long referenced) {
        ByteString key = dbKey(id);
        return RowMutation.create(backend.tableObjsId, key).setCell(FAMILY_OBJS, QUALIFIER_OBJ_REFERENCED, CELL_TIMESTAMP, copyFromUtf8(Long.toString(referenced)));
    }

    @Override
    @Nonnull
    public boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateReferenced(List<ObjId> updateReferenced) {
        List<ApiFuture<?>> futures = new ArrayList<>(updateReferenced.size());
        long referenced = config.currentTimeMicros();
        for (ObjId id : updateReferenced) {
            futures.add(backend.client().mutateRowAsync(mutationForUpdateReferenced(id, referenced)));
        }
        try {
            ApiFutures.allAsList(futures).get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteObj(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("FutureReturnValueIgnored")
    public void deleteObjs(@Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObj(@Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("FutureReturnValueIgnored")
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
    private ConditionalRowMutation mutationForConditional(@Nonnull UpdateableObj obj, Mutation mutation) {
        Filters.ChainFilter objTypeFilter = FILTERS.chain().filter(FILTERS.qualifier().exactMatch(QUALIFIER_OBJ_TYPE)).filter(FILTERS.value().exactMatch(OBJ_TYPE_VALUES.get(obj.type())));
        Filters.ChainFilter objVersionFilter = FILTERS.chain().filter(FILTERS.qualifier().exactMatch(QUALIFIER_OBJ_VERS)).filter(FILTERS.value().exactMatch(obj.versionToken()));
        Filter condition = FILTERS.condition(objTypeFilter).then(objVersionFilter).otherwise(FILTERS.block());
        return conditionalRowMutation(obj, condition, mutation);
    }

    @Nonnull
    private ConditionalRowMutation conditionalRowMutation(@Nonnull Obj obj, @Nonnull Filter condition, @Nonnull Mutation mutation) {
        checkArgument(obj.id() != null, "Obj to store must have a non-null ID");
        ByteString key = dbKey(obj.id());
        return ConditionalRowMutation.create(backend.tableObjsId, key).condition(condition).then(mutation);
    }

    @Nonnull
    private Mutation objectWriteMutation(@Nonnull Obj obj, long referenced, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        int incrementalIndexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIncrementalIndexSizeLimit();
        int indexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIndexSegmentSizeLimit();
        byte[] serialized = serializeObj(obj, incrementalIndexSizeLimit, indexSizeLimit, false);
        return objToMutation(obj, referenced, Mutation.create(), serialized);
    }

    static <M extends MutationApi<M>> M objToMutation(Obj obj, long referenced, M mutation, byte[] serialized) {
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

        private final Query.QueryPaginator paginator;

        private Iterator<Row> iter;

        private ByteString lastKey;

        ScanAllObjectsIterator(Set<ObjType> returnedObjTypes) {
            Query q = Query.create(backend.tableObjsId).prefix(keyPrefix);
            Filters.ChainFilter filterChain = FILTERS.chain().filter(FILTERS.family().exactMatch(FAMILY_OBJS));
            if (!returnedObjTypes.isEmpty()) {
                Filters.InterleaveFilter typeFilter = null;
                boolean all = true;
                for (ObjType type : ObjTypes.allObjTypes()) {
                    boolean match = returnedObjTypes.contains(type);
                    if (match) {
                        if (typeFilter == null) {
                            typeFilter = FILTERS.interleave();
                        }
                        typeFilter.filter(FILTERS.chain().filter(FILTERS.qualifier().exactMatch(QUALIFIER_OBJ_TYPE)).filter(FILTERS.value().exactMatch(OBJ_TYPE_VALUES.get(type))));
                    } else {
                        all = false;
                    }
                }
                if (typeFilter == null) {
                    throw new IllegalArgumentException("No object types matched the provided predicate");
                }
                if (!all) {
                    // Condition filters are generally not recommended because they are slower, but
                    // scanAllObjects is not meant to be particularly efficient. The fact that we are also
                    // limiting the query to a row prefix should alleviate the performance impact.
                    filterChain.filter(FILTERS.condition(typeFilter).then(FILTERS.pass()).otherwise(FILTERS.block()));
                }
            }
            filterChain.filter(FILTERS.qualifier().regex(QUALIFIER_OBJS_OR_VERS));
            this.paginator = q.filter(filterChain).createPaginator(100);
            this.iter = backend.client().readRows(paginator.getNextQuery()).iterator();
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Obj computeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private Obj objFromRow(Row row) {
        ByteString key = row.getKey().substring(keyPrefix.size());
        ObjId id = objIdFromByteBuffer(key.asReadOnlyByteBuffer());
        List<RowCell> objReferenced = row.getCells(FAMILY_OBJS, QUALIFIER_OBJ_REFERENCED);
        long referenced = objReferenced.isEmpty() ? -1L : Long.parseLong(objReferenced.get(0).getValue().toStringUtf8());
        List<RowCell> objCells = row.getCells(FAMILY_OBJS, QUALIFIER_OBJS);
        ByteBuffer obj = objCells.get(0).getValue().asReadOnlyByteBuffer();
        List<RowCell> objVersionCells = row.getCells(FAMILY_OBJS, QUALIFIER_OBJ_VERS);
        String versionToken = objVersionCells.isEmpty() ? null : objVersionCells.get(0).getValue().toStringUtf8();
        return deserializeObj(id, referenced, obj, versionToken);
    }

    private <ID, R> void bulkFetch(TableId tableId, ID[] ids, R[] r, Function<ID, ByteString> keyGen, Function<Row, R> resultGen, Consumer<ID> notFound) throws InterruptedException, ExecutionException, TimeoutException {
        int num = ids.length;
        if (num == 0) {
            return;
        }
        ApiFuture<Row>[] handles;
        if (num <= MAX_PARALLEL_READS) {
            handles = doBulkFetch(ids, keyGen, key -> backend.client().readRowAsync(tableId, key));
        } else {
            try (Batcher<ByteString, Row> batcher = backend.client().newBulkReadRowsBatcher(tableId)) {
                handles = doBulkFetch(ids, keyGen, batcher::add);
            }
        }
        for (int idx = 0; idx < num; idx++) {
            ApiFuture<Row> handle = handles[idx];
            if (handle != null) {
                Row row = handle.get(apiTimeoutMillis, MILLISECONDS);
                if (row != null) {
                    r[idx] = resultGen.apply(row);
                } else {
                    notFound.accept(ids[idx]);
                }
            }
        }
    }

    private <ID> ApiFuture<Row>[] doBulkFetch(ID[] ids, Function<ID, ByteString> keyGen, Function<ByteString, ApiFuture<Row>> handleGen) {
        int num = ids.length;
        @SuppressWarnings("unchecked")
        ApiFuture<Row>[] handles = new ApiFuture[num];
        for (int idx = 0; idx < num; idx++) {
            ID id = ids[idx];
            if (id != null) {
                ByteString key = keyGen.apply(id);
                handles[idx] = handleGen.apply(key);
            }
        }
        return handles;
    }
}
