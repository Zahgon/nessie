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
package org.projectnessie.versioned.storage.jdbc.serializers;

import static org.projectnessie.versioned.storage.common.indexes.StoreKey.keyFromString;
import static org.projectnessie.versioned.storage.common.objtypes.IndexStripe.indexStripe;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromByteBuffer;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.deserializeBytes;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.deserializeObjId;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.deserializeObjIds;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.serializeBytes;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.serializeObjId;
import static org.projectnessie.versioned.storage.jdbc.JdbcSerde.serializeObjIds;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.function.Function;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.objtypes.CommitHeaders;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitType;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.HeaderEntry;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.Headers;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.Stripe;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.Stripes;
import org.projectnessie.versioned.storage.jdbc.DatabaseSpecific;
import org.projectnessie.versioned.storage.jdbc.JdbcColumnType;

public class CommitObjSerializer implements ObjSerializer<CommitObj> {

    public static final ObjSerializer<CommitObj> INSTANCE = new CommitObjSerializer();

    private static final String COL_COMMIT_CREATED = "c_created";

    private static final String COL_COMMIT_SEQ = "c_seq";

    private static final String COL_COMMIT_MESSAGE = "c_message";

    private static final String COL_COMMIT_HEADERS = "c_headers";

    private static final String COL_COMMIT_REFERENCE_INDEX = "c_reference_index";

    private static final String COL_COMMIT_REFERENCE_INDEX_STRIPES = "c_reference_index_stripes";

    private static final String COL_COMMIT_TAIL = "c_tail";

    private static final String COL_COMMIT_SECONDARY_PARENTS = "c_secondary_parents";

    private static final String COL_COMMIT_INCREMENTAL_INDEX = "c_incremental_index";

    private static final String COL_COMMIT_INCOMPLETE_INDEX = "c_incomplete_index";

    private static final String COL_COMMIT_TYPE = "c_commit_type";

    private static final Map<String, JdbcColumnType> COLS = ImmutableMap.<String, JdbcColumnType>builder().put(COL_COMMIT_CREATED, JdbcColumnType.BIGINT).put(COL_COMMIT_SEQ, JdbcColumnType.BIGINT).put(COL_COMMIT_MESSAGE, JdbcColumnType.VARCHAR).put(COL_COMMIT_HEADERS, JdbcColumnType.VARBINARY).put(COL_COMMIT_REFERENCE_INDEX, JdbcColumnType.OBJ_ID).put(COL_COMMIT_REFERENCE_INDEX_STRIPES, JdbcColumnType.VARBINARY).put(COL_COMMIT_TAIL, JdbcColumnType.OBJ_ID_LIST).put(COL_COMMIT_SECONDARY_PARENTS, JdbcColumnType.OBJ_ID_LIST).put(COL_COMMIT_INCREMENTAL_INDEX, JdbcColumnType.VARBINARY).put(COL_COMMIT_INCOMPLETE_INDEX, JdbcColumnType.BOOL).put(COL_COMMIT_TYPE, JdbcColumnType.NAME).build();

    private CommitObjSerializer() {
    }

    @Override
    public Map<String, JdbcColumnType> columns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serialize(PreparedStatement ps, CommitObj obj, int incrementalIndexLimit, int maxSerializedIndexSize, Function<String, Integer> nameToIdx, DatabaseSpecific databaseSpecific) throws SQLException, ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommitObj deserialize(ResultSet rs, ObjType type, ObjId id, long referenced, String versionToken) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
