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
package org.projectnessie.catalog.service.objtypes.transfer;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Content.Type.ICEBERG_VIEW;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromByteArray;
import static org.projectnessie.versioned.storage.common.persist.ObjIdHasher.objIdHasher;
import org.projectnessie.model.Content;
import org.projectnessie.model.IcebergContent;
import org.projectnessie.versioned.storage.common.persist.ObjId;

public final class CatalogObjIds {

    public static final ObjId LAKEHOUSE_CONFIG_ID = objIdFromByteArray("lakehouse-config".getBytes(UTF_8));

    private CatalogObjIds() {
    }

    public static ObjId snapshotIdForContent(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId entityIdForContent(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
