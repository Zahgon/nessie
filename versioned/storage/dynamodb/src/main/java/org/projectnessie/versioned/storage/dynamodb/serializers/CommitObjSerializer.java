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
package org.projectnessie.versioned.storage.dynamodb.serializers;

import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.storage.common.objtypes.CommitHeaders.newCommitHeaders;
import static org.projectnessie.versioned.storage.common.objtypes.CommitObj.commitBuilder;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToBool;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToBytes;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToObjId;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToObjIds;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToString;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.bytesAttribute;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.fromStripesAttrList;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.objIdToAttribute;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.objIdsAttribute;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.stripesAttrList;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromBool;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromL;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromM;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromS;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.objtypes.CommitHeaders;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitType;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

public class CommitObjSerializer implements ObjSerializer<CommitObj> {

    public static final CommitObjSerializer INSTANCE = new CommitObjSerializer();

    private static final String COL_COMMIT = "c";

    private static final String COL_COMMIT_CREATED = "c";

    private static final String COL_COMMIT_SEQ = "q";

    private static final String COL_COMMIT_MESSAGE = "m";

    private static final String COL_COMMIT_HEADERS = "h";

    private static final String COL_COMMIT_REFERENCE_INDEX = "x";

    private static final String COL_COMMIT_REFERENCE_INDEX_STRIPES = "r";

    private static final String COL_COMMIT_TAIL = "t";

    private static final String COL_COMMIT_SECONDARY_PARENTS = "s";

    private static final String COL_COMMIT_INCREMENTAL_INDEX = "i";

    private static final String COL_COMMIT_INCOMPLETE_INDEX = "n";

    private static final String COL_COMMIT_TYPE = "y";

    private CommitObjSerializer() {
    }

    @Override
    public String attributeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void toMap(CommitObj obj, Map<String, AttributeValue> i, int incrementalIndexSize, int maxSerializedIndexSize) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommitObj fromMap(ObjId id, ObjType type, long referenced, Map<String, AttributeValue> i, String versionToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
