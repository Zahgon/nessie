/*
 * Copyright (C) 2026 Dremio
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
import org.projectnessie.model.RepositoryConfig;
import tools.jackson.databind.DatabindContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.jsontype.impl.TypeIdResolverBase;

/**
 * Dynamic {@link RepositoryConfig} object (de)serialization for <em>Jackson 3</em>.
 */
public final class Jackson3RepositoryConfigTypeIdResolver extends TypeIdResolverBase {

    private JavaType baseType;

    public Jackson3RepositoryConfigTypeIdResolver() {
    }

    @Override
    public void init(JavaType bt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String idFromValue(DatabindContext context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String idFromValueAndType(DatabindContext context, Object value, Class<?> suggestedType) {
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
