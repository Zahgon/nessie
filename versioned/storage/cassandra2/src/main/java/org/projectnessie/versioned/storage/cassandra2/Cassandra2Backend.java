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

import static com.datastax.oss.driver.api.core.ConsistencyLevel.LOCAL_QUORUM;
import static com.datastax.oss.driver.api.core.ConsistencyLevel.LOCAL_SERIAL;
import static com.google.common.base.Preconditions.checkState;
import static com.google.common.collect.ImmutableMap.toImmutableMap;
import static com.google.common.collect.ImmutableSet.toImmutableSet;
import static java.lang.String.format;
import static java.util.Map.entry;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_ID;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_TYPE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_VALUE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_OBJ_VERS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_CREATED_AT;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_DELETED;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_EXTENDED_INFO;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_NAME;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_POINTER;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REFS_PREVIOUS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.COL_REPO_ID;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.CREATE_TABLE_OBJS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.CREATE_TABLE_REFS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.ERASE_OBJ;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.ERASE_OBJS_SCAN;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.ERASE_REF;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.ERASE_REFS_SCAN;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.MAX_CONCURRENT_BATCH_READS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.MAX_CONCURRENT_DELETES;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.SELECT_BATCH_SIZE;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.TABLE_OBJS;
import static org.projectnessie.versioned.storage.cassandra2.Cassandra2Constants.TABLE_REFS;
import com.datastax.oss.driver.api.core.AllNodesFailedException;
import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.DriverException;
import com.datastax.oss.driver.api.core.DriverTimeoutException;
import com.datastax.oss.driver.api.core.cql.AsyncResultSet;
import com.datastax.oss.driver.api.core.cql.BoundStatement;
import com.datastax.oss.driver.api.core.cql.BoundStatementBuilder;
import com.datastax.oss.driver.api.core.cql.PreparedStatement;
import com.datastax.oss.driver.api.core.cql.ResultSet;
import com.datastax.oss.driver.api.core.cql.Row;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.metadata.Metadata;
import com.datastax.oss.driver.api.core.metadata.schema.ColumnMetadata;
import com.datastax.oss.driver.api.core.metadata.schema.KeyspaceMetadata;
import com.datastax.oss.driver.api.core.metadata.schema.TableMetadata;
import com.datastax.oss.driver.api.core.servererrors.QueryConsistencyException;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.agrona.collections.Hashing;
import org.agrona.collections.Object2IntHashMap;
import org.projectnessie.versioned.storage.common.exceptions.UnknownOperationResultException;
import org.projectnessie.versioned.storage.common.persist.Backend;
import org.projectnessie.versioned.storage.common.persist.PersistFactory;

public final class Cassandra2Backend implements Backend {

    private final Cassandra2BackendConfig config;

    private final boolean closeClient;

    private final Map<String, PreparedStatement> statements = new ConcurrentHashMap<>();

    private final CqlSession session;

    public Cassandra2Backend(Cassandra2BackendConfig config, boolean closeClient) {
        this.config = config;
        this.session = requireNonNull(config.client());
        this.closeClient = closeClient;
    }

    <K, R> BatchedQuery<K, R> newBatchedQuery(Function<List<K>, CompletionStage<AsyncResultSet>> queryBuilder, Function<Row, R> rowToResult, Function<R, K> idExtractor, int results, Class<? extends R> elementType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface BatchedQuery<K, R> extends AutoCloseable {

        void add(K key, int index);

        R[] finish();

        @Override
        void close();
    }

    private static final class BatchedQueryImpl<K, R> implements BatchedQuery<K, R> {

        private static final AtomicLong ID_GEN = new AtomicLong();

        private static final long BATCH_TIMEOUT_MILLIS = SECONDS.toMillis(30);

        private final long id;

        private final Function<List<K>, CompletionStage<AsyncResultSet>> queryBuilder;

        private final List<K> keys = new ArrayList<>();

        private final Semaphore permits = new Semaphore(MAX_CONCURRENT_BATCH_READS);

        private final Function<Row, R> rowToResult;

        private final Function<R, K> idExtractor;

        private final Object2IntHashMap<K> idToIndex;

        private final AtomicReferenceArray<R> result;

        private final Class<? extends R> elementType;

        private volatile Throwable failure;

        private volatile int queryCount;

        private volatile int queriesCompleted;

        // A "hard", long timeout that's reset for every new submitted query.
        private volatile long timeoutAt;

        BatchedQueryImpl(Function<List<K>, CompletionStage<AsyncResultSet>> queryBuilder, Function<Row, R> rowToResult, Function<R, K> idExtractor, int results, Class<? extends R> elementType) {
            this.idToIndex = new Object2IntHashMap<>(results * 2, Hashing.DEFAULT_LOAD_FACTOR, -1);
            this.result = new AtomicReferenceArray<>(results);
            this.elementType = elementType;
            this.rowToResult = rowToResult;
            this.idExtractor = idExtractor;
            this.queryBuilder = queryBuilder;
            this.id = ID_GEN.incrementAndGet();
            setNewTimeout();
        }

        private void setNewTimeout() {
            this.timeoutAt = System.currentTimeMillis() + BATCH_TIMEOUT_MILLIS;
        }

        @Override
        public void add(K key, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void noteException(Throwable ex) {
            synchronized (this) {
                Throwable curr = failure;
                if (curr != null) {
                    curr.addSuppressed(ex);
                } else {
                    failure = ex;
                }
            }
        }

        private void flush() {
            if (keys.isEmpty()) {
                return;
            }
            List<K> batchKeys = new ArrayList<>(keys);
            keys.clear();
            synchronized (this) {
                queryCount++;
            }
            Consumer<CompletionStage<AsyncResultSet>> terminate = query -> {
                // Remove the completed query from the queue, so another query can be submitted
                permits.release();
                // Increment the number of completed queries and notify the "driver"
                synchronized (this) {
                    queriesCompleted++;
                    this.notify();
                }
            };
            CompletionStage<AsyncResultSet> query = queryBuilder.apply(batchKeys);
            BiFunction<AsyncResultSet, Throwable, ?> pageHandler = new BiFunction<>() {

                @Override
                public Object apply(AsyncResultSet rs, Throwable ex) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
            try {
                permits.acquire();
                setNewTimeout();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            query.handleAsync(pageHandler);
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R[] finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private R[] resultToArray() {
            int l = result.length();
            @SuppressWarnings("unchecked")
            R[] r = (R[]) Array.newInstance(elementType, l);
            for (int i = 0; i < l; i++) {
                r[i] = result.get(i);
            }
            return r;
        }
    }

    @Nonnull
    BoundStatement buildStatement(String cql, boolean idempotent, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    BoundStatementBuilder newBoundStatementBuilder(String cql, boolean idempotent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean executeCas(BoundStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ResultSet execute(BoundStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CompletionStage<AsyncResultSet> executeAsync(BoundStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RuntimeException unhandledException(DriverException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isUnknownOperationResult(DriverException e) {
        return e instanceof QueryConsistencyException || e instanceof DriverTimeoutException;
    }

    @Override
    @Nonnull
    public PersistFactory createFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> setupSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void createTableIfNotExists(KeyspaceMetadata meta, String tableName, String createTable, Set<CqlColumn> expectedColumns, List<CqlColumn> expectedPrimaryKey) {
        Optional<TableMetadata> table = meta.getTable(tableName);
        createTable = format(createTable, meta.getName());
        if (table.isPresent()) {
            checkState(checkPrimaryKey(table.get(), expectedPrimaryKey), "Expected primary key columns %s do not match existing primary key columns %s for table '%s'. DDL template:\n%s", expectedPrimaryKey.stream().map(col -> entry(col.name(), col.type().dataType())).collect(toImmutableMap(Entry::getKey, Entry::getValue)), table.get().getPartitionKey().stream().map(col -> entry(col.getName(), col.getType())).collect(toImmutableMap(Entry::getKey, Entry::getValue)), tableName, createTable);
            List<String> missingColumns = checkColumns(table.get(), expectedColumns);
            if (!missingColumns.isEmpty()) {
                throw new IllegalStateException(format("The database table %s is missing mandatory columns %s.%nFound columns : %s%nExpected columns : %s%nDDL template:\n%s", tableName, sortedColumnNames(missingColumns), sortedColumnNames(table.get().getColumns().keySet()), sortedColumnNames(expectedColumns), createTable));
            }
            // Existing table looks compatible
            return;
        }
        SimpleStatement stmt = SimpleStatement.builder(createTable).setTimeout(config.ddlTimeout()).build();
        session.execute(stmt);
    }

    private static String sortedColumnNames(Collection<?> input) {
        return input.stream().map(Object::toString).sorted().collect(Collectors.joining(","));
    }

    private boolean checkPrimaryKey(TableMetadata table, List<CqlColumn> expectedPrimaryKey) {
        List<ColumnMetadata> partitionKey = table.getPartitionKey();
        if (partitionKey.size() == expectedPrimaryKey.size()) {
            for (int i = 0; i < partitionKey.size(); i++) {
                ColumnMetadata column = partitionKey.get(i);
                CqlColumn expectedColumn = expectedPrimaryKey.get(i);
                if (!column.getName().asInternal().equals(expectedColumn.name()) || !column.getType().equals(expectedColumn.type().dataType())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private List<String> checkColumns(TableMetadata table, Set<CqlColumn> expectedColumns) {
        List<String> missing = new ArrayList<>();
        for (CqlColumn expectedColumn : expectedColumns) {
            if (table.getColumn(expectedColumn.name()).isEmpty()) {
                missing.add(expectedColumn.name());
            }
        }
        return missing;
    }

    @Override
    public void eraseRepositories(Set<String> repositoryIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
