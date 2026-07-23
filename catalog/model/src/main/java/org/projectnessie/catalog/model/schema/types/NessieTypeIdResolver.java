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
package org.projectnessie.catalog.model.schema.types;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase;
import java.util.Locale;

/**
 * Jackson helper class to resolve a {@link NessieType} in a {@link NessieTypeSpec}.
 */
public class NessieTypeIdResolver extends TypeIdResolverBase {

    private JavaType baseType;

    public NessieTypeIdResolver() {
    }

    @Override
    public void init(JavaType bt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String idFromValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String idFromValueAndType(Object value, Class<?> suggestedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonTypeInfo.Id getMechanism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getId(Object value) {
        if (value instanceof NessieTypeSpec nessieTypeSpec) {
            return nessieTypeSpec.type().lowerCaseName();
        }
        return null;
    }

    @Override
    public JavaType typeFromId(DatabindContext context, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
