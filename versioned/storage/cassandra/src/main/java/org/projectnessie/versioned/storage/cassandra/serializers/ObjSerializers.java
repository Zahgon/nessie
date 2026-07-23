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
package org.projectnessie.versioned.storage.cassandra.serializers;

import jakarta.annotation.Nonnull;
import java.util.HashSet;
import java.util.Set;
import org.projectnessie.versioned.storage.cassandra.CqlColumn;
import org.projectnessie.versioned.storage.common.objtypes.StandardObjType;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjType;

public final class ObjSerializers {

    public static final Set<ObjSerializer<?>> ALL_SERIALIZERS = Set.of(CommitObjSerializer.INSTANCE, ContentValueObjSerializer.INSTANCE, IndexSegmentsObjSerializer.INSTANCE, IndexObjSerializer.INSTANCE, RefObjSerializer.INSTANCE, StringObjSerializer.INSTANCE, TagObjSerializer.INSTANCE, UniqueIdObjSerializer.INSTANCE, CustomObjSerializer.INSTANCE);

    static {
        Set<String> columnNames = new HashSet<>();
        ALL_SERIALIZERS.forEach(serializer -> {
            for (CqlColumn col : serializer.columns()) {
                if (!columnNames.add(col.name())) {
                    throw new IllegalStateException("Duplicate column name: " + col);
                }
            }
        });
    }

    @Nonnull
    public static ObjSerializer<Obj> forType(@Nonnull ObjType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
