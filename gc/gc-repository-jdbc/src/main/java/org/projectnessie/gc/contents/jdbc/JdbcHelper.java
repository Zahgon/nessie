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
package org.projectnessie.gc.contents.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class JdbcHelper {

    private JdbcHelper() {
    }

    @SuppressWarnings("SqlSourceToSinkFlow")
    public static void createTables(Connection connection, boolean ifNotExists) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "SqlSourceToSinkFlow", "SqlDialectInspection", "SqlNoDataSourceInspection" })
    public static void dropTables(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean tableExists(Connection connection, String tableName) throws SQLException {
        DatabaseMetaData meta = connection.getMetaData();
        if (meta.storesUpperCaseIdentifiers()) {
            tableName = tableName.toUpperCase(Locale.ROOT);
        }
        String catalog = connection.getCatalog();
        String schema = connection.getSchema();
        try (ResultSet rs = meta.getTables(catalog, schema, tableName, new String[] { "TABLE" })) {
            return rs.next();
        }
    }

    public static Map<String, String> getCreateTableStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Exception forClose(List<AutoCloseable> closeables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface WithStatement<R> {

        R withStatement(Connection connection, PreparedStatement preparedStatement) throws SQLException;
    }

    @FunctionalInterface
    interface Prepare {

        void prepare(PreparedStatement preparedStatement) throws SQLException;
    }

    @FunctionalInterface
    interface FromRow<R> {

        R fromRow(ResultSet resultSet) throws SQLException;
    }

    static final class ResultSetSplit<R> extends AbstractSpliterator<R> {

        private final Supplier<Connection> connectionSupplier;

        private final int fetchSize;

        private final Consumer<AutoCloseable> closeables;

        private final String sql;

        private final Prepare prepare;

        private final FromRow<R> fromRow;

        private ResultSet resultSet;

        ResultSetSplit(Supplier<Connection> connectionSupplier, int fetchSize, Consumer<AutoCloseable> closeables, String sql, Prepare prepare, FromRow<R> fromRow) {
            super(Long.MAX_VALUE, 0);
            this.connectionSupplier = connectionSupplier;
            this.fetchSize = fetchSize;
            this.closeables = closeables;
            this.sql = sql;
            this.prepare = prepare;
            this.fromRow = fromRow;
        }

        @Override
        public boolean tryAdvance(Consumer<? super R> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static boolean isIntegrityConstraintViolation(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Postgres &amp; Cockroach integrity constraint violation.
     */
    static final String CONSTRAINT_VIOLATION_SQL_STATE = "23505";

    /**
     * H2 integrity constraint violation.
     */
    static final int CONSTRAINT_VIOLATION_SQL_CODE = 23505;
}
