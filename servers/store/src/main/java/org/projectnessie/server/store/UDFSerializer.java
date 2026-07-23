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
package org.projectnessie.server.store;

import org.projectnessie.model.Content;
import org.projectnessie.model.UDF;
import org.projectnessie.server.store.proto.ObjectTypes;

public final class UDFSerializer extends BaseSerializer<UDF> {

    @Override
    public Content.Type contentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int payload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void toStoreOnRefState(UDF udf, ObjectTypes.Content.Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected UDF valueFromStore(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
