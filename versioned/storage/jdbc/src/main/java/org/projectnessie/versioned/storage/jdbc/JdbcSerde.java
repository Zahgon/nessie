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
package org.projectnessie.versioned.storage.jdbc;

import static java.util.Collections.emptyList;
import static org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations.unsafeWrap;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromString;
import static org.projectnessie.versioned.storage.jdbc.SqlConstants.COL_REFS_CREATED_AT;
import static org.projectnessie.versioned.storage.jdbc.SqlConstants.COL_REFS_DELETED;
import static org.projectnessie.versioned.storage.jdbc.SqlConstants.COL_REFS_EXTENDED_INFO;
import static org.projectnessie.versioned.storage.jdbc.SqlConstants.COL_REFS_NAME;
import static org.projectnessie.versioned.storage.jdbc.SqlConstants.COL_REFS_POINTER;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializePreviousPointers;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Reference;

public class JdbcSerde {

    public static void serializeBytes(PreparedStatement ps, int idx, ByteString blob, DatabaseSpecific databaseSpecific) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteString deserializeBytes(ResultSet rs, String col) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId deserializeObjId(ResultSet rs, String col) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeObjId(PreparedStatement ps, int col, ObjId value, DatabaseSpecific databaseSpecific) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SameParameterValue")
    public static List<ObjId> deserializeObjIds(ResultSet rs, String col) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deserializeObjIds(ResultSet rs, String col, Consumer<ObjId> consumer) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeObjIds(PreparedStatement ps, int col, List<ObjId> values, DatabaseSpecific databaseSpecific) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reference deserializeReference(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
