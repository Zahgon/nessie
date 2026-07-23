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
package org.projectnessie.versioned.storage.mongodb.serializers;

import static org.projectnessie.versioned.storage.common.objtypes.CommitHeaders.newCommitHeaders;
import static org.projectnessie.versioned.storage.common.objtypes.TagObj.tag;
import static org.projectnessie.versioned.storage.mongodb.MongoDBSerde.binaryToBytes;
import static org.projectnessie.versioned.storage.mongodb.MongoDBSerde.bytesToBinary;
import java.util.List;
import org.bson.Document;
import org.bson.types.Binary;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.objtypes.CommitHeaders;
import org.projectnessie.versioned.storage.common.objtypes.TagObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;

public class TagObjSerializer implements ObjSerializer<TagObj> {

    public static final TagObjSerializer INSTANCE = new TagObjSerializer();

    private static final String COL_TAG = "t";

    private static final String COL_TAG_MESSAGE = "m";

    private static final String COL_TAG_HEADERS = "h";

    private static final String COL_TAG_SIGNATURE = "s";

    private TagObjSerializer() {
    }

    @Override
    public String fieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void objToDoc(TagObj obj, Document doc, int incrementalIndexLimit, int maxSerializedIndexSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TagObj docToObj(ObjId id, ObjType type, long referenced, Document doc, String versionToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
