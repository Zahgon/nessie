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
package org.projectnessie.model.types;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase;
import org.projectnessie.model.RepositoryConfig;

/**
 * Dynamic {@link RepositoryConfig} object (de)serialization for <em>Jackson</em>.
 */
public final class RepositoryConfigTypeIdResolver extends TypeIdResolverBase {

    private JavaType baseType;

    public RepositoryConfigTypeIdResolver() {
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
        if (value instanceof RepositoryConfig repositoryConfig) {
            return repositoryConfig.getType().name();
        }
        return null;
    }

    @Override
    public JavaType typeFromId(DatabindContext context, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
