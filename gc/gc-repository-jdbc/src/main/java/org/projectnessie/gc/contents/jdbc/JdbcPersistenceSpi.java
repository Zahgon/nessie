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

import static com.google.common.base.Throwables.getStackTraceAsString;
import static org.projectnessie.gc.contents.ContentReference.icebergContent;
import static org.projectnessie.gc.contents.jdbc.JdbcHelper.isIntegrityConstraintViolation;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.ADD_CONTENT;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.DELETE_FILE_DELETIONS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.DELETE_LIVE_CONTENTS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.DELETE_LIVE_CONTENT_SET;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.DELETE_LIVE_SET_LOCATIONS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.ERROR_LENGTH;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.FINISH_EXPIRE;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.FINISH_IDENTIFY;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.INSERT_CONTENT_LOCATION;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.INSERT_FILE_DELETIONS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_ALL_LIVE_CONTENT_SETS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_CONTENT_COUNT;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_CONTENT_IDS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_CONTENT_LOCATION;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_CONTENT_LOCATION_ALL;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_CONTENT_REFERENCES;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_FILE_DELETIONS;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.SELECT_LIVE_CONTENT_SET;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.START_EXPIRE;
import static org.projectnessie.gc.contents.jdbc.SqlDmlDdl.START_IDENTIFY;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Content.Type.ICEBERG_VIEW;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.MustBeClosed;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;
import javax.sql.DataSource;
import org.immutables.value.Value;
import org.intellij.lang.annotations.Language;
import org.projectnessie.gc.contents.ContentReference;
import org.projectnessie.gc.contents.LiveContentSet;
import org.projectnessie.gc.contents.LiveContentSetNotFoundException;
import org.projectnessie.gc.contents.jdbc.JdbcHelper.FromRow;
import org.projectnessie.gc.contents.jdbc.JdbcHelper.Prepare;
import org.projectnessie.gc.contents.jdbc.JdbcHelper.ResultSetSplit;
import org.projectnessie.gc.contents.jdbc.JdbcHelper.WithStatement;
import org.projectnessie.gc.contents.spi.PersistenceSpi;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.types.ContentTypes;
import org.projectnessie.storage.uri.StorageUri;

@Value.Immutable
public abstract class JdbcPersistenceSpi implements PersistenceSpi {

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "UnusedReturnValue", "unused" })
    public interface Builder {

        Builder dataSource(DataSource dataSource);

        Builder fetchSize(int fetchSize);

        JdbcPersistenceSpi build();
    }

    @Value.Lazy
    protected String productName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startIdentifyLiveContents(UUID liveSetId, Instant created) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finishedIdentifyLiveContents(UUID liveSetId, Instant finished, @Nullable @jakarta.annotation.Nullable Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LiveContentSet startExpireContents(UUID liveSetId, Instant started) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LiveContentSet finishedExpireContents(UUID liveSetId, Instant finished, @Nullable @jakarta.annotation.Nullable Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String trimError(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void verifyStatusUpdate(Connection conn, PreparedStatement stmt, LiveContentSet.Status expectedStatus, UUID liveSetId) throws SQLException {
        if (stmt.executeUpdate() != 1) {
            LiveContentSet current = currentLiveSet(conn, liveSetId);
            Preconditions.checkState(current.status() == expectedStatus, "Expected current status of %s, but is %s", expectedStatus, current.status());
        }
    }

    @Override
    public long fetchDistinctContentIdCount(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @MustBeClosed
    public Stream<String> fetchContentIds(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long addIdentifiedLiveContent(UUID liveSetId, Stream<ContentReference> contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @MustBeClosed
    public Stream<ContentReference> fetchContentReferences(UUID liveSetId, String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void associateBaseLocations(UUID liveSetId, String contentId, Collection<StorageUri> baseLocations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @MustBeClosed
    public Stream<StorageUri> fetchBaseLocations(UUID liveSetId, String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @MustBeClosed
    public Stream<StorageUri> fetchAllBaseLocations(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteLiveContentSet(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LiveContentSet currentLiveSet(Connection conn, UUID liveSetId) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_LIVE_CONTENT_SET)) {
            return queryLiveContentSet(liveSetId, stmt);
        }
    }

    @Override
    public LiveContentSet getLiveContentSet(UUID liveSetId) throws LiveContentSetNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LiveContentSet queryLiveContentSet(UUID liveSetId, PreparedStatement stmt) throws SQLException {
        stmt.setString(1, liveSetId.toString());
        stmt.setFetchSize(fetchSize());
        try (ResultSet rs = stmt.executeQuery()) {
            rs.setFetchSize(fetchSize());
            if (!rs.next()) {
                throw new IllegalStateException(new LiveContentSetNotFoundException(liveSetId));
            }
            return liveContentSet(rs);
        }
    }

    @Override
    @MustBeClosed
    public Stream<LiveContentSet> getAllLiveContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long addFileDeletions(UUID liveSetId, Stream<FileReference> files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<FileReference> fetchFileDeletions(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FileReference fileObject(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ContentReference contentReference(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    LiveContentSet liveContentSet(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String decorateInsertStatement(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Connection connection() {
        try {
            return dataSource().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("SqlSourceToSinkFlow")
    <R> R singleStatement(@Language("SQL") String sql, WithStatement<R> withStatement, boolean modifyingStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> Stream<R> streamingResult(@Language("SQL") String sql, Prepare prepare, FromRow<R> fromRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract DataSource dataSource();

    abstract int fetchSize();
}
