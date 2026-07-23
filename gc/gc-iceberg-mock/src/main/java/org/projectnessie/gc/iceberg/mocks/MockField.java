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
package org.projectnessie.gc.iceberg.mocks;

import org.apache.iceberg.types.Types;
import org.apache.iceberg.types.Types.NestedField;
import org.immutables.value.Value;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

@Value.Immutable
public abstract class MockField {

    @Value.Lazy
    public JsonNode jsonNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public boolean required() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public String type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Auxiliary
    public NestedField toNestedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
