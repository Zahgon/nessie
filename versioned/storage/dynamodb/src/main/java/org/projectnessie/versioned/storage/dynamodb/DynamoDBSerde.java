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
package org.projectnessie.versioned.storage.dynamodb;

import static org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations.unsafeWrap;
import static org.projectnessie.versioned.storage.common.indexes.StoreKey.keyFromString;
import static org.projectnessie.versioned.storage.common.objtypes.IndexStripe.indexStripe;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromByteBuffer;
import static software.amazon.awssdk.core.SdkBytes.fromByteBuffer;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromB;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromL;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromM;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromS;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.objtypes.IndexStripe;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

public final class DynamoDBSerde {

    private static final String COL_STRIPES_FIRST_KEY = "f";

    private static final String COL_STRIPES_LAST_KEY = "l";

    private static final String COL_STRIPES_SEGMENT = "s";

    private DynamoDBSerde() {
    }

    public static void attributeToObjIds(Map<String, AttributeValue> i, String n, Consumer<ObjId> receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String attributeToString(Map<String, AttributeValue> i, String n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteString attributeToBytes(Map<String, AttributeValue> i, String n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean attributeToBool(Map<String, AttributeValue> i, String n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId attributeToObjId(Map<String, AttributeValue> i, String n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId attributeToObjId(AttributeValue v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void objIdToAttribute(Map<String, AttributeValue> i, String n, ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void objIdsAttribute(Map<String, AttributeValue> i, String n, List<ObjId> l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void bytesAttribute(Map<String, AttributeValue> i, String n, ByteString b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fromStripesAttrList(AttributeValue attrList, Consumer<IndexStripe> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AttributeValue stripesAttrList(List<IndexStripe> stripes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
