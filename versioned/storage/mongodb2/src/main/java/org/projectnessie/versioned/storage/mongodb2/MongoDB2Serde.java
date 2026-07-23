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
package org.projectnessie.versioned.storage.mongodb2;

import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.toList;
import static org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations.unsafeWrap;
import static org.projectnessie.versioned.storage.common.indexes.StoreKey.keyFromString;
import static org.projectnessie.versioned.storage.common.objtypes.IndexStripe.indexStripe;
import jakarta.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bson.Document;
import org.bson.types.Binary;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.objtypes.IndexStripe;
import org.projectnessie.versioned.storage.common.persist.ObjId;

public final class MongoDB2Serde {

    private static final String COL_STRIPES_FIRST_KEY = "f";

    private static final String COL_STRIPES_LAST_KEY = "l";

    private static final String COL_STRIPES_SEGMENT = "s";

    private MongoDB2Serde() {
    }

    public static Binary bytesToBinary(ByteString bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteString binaryToBytes(Binary binary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Binary objIdToBinary(ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId binaryToObjId(Binary id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void objIdsToDoc(Document doc, String n, List<ObjId> ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Binary> objIdsToBinary(List<ObjId> ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ObjId> binaryToObjIds(List<Binary> ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void binaryToObjIds(List<Binary> ids, Consumer<ObjId> receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fromStripesDocList(Document doc, String attrName, Consumer<IndexStripe> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static List<Document> stripesToDocs(List<IndexStripe> stripes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
