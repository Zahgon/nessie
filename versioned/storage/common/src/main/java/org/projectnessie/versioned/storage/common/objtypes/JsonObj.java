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
package org.projectnessie.versioned.storage.common.objtypes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import org.immutables.value.Value;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;

/**
 * A generic {@link Obj} that can be used to store any JSON-serializable object.
 */
@Value.Immutable
@JsonSerialize(as = ImmutableJsonObj.class)
@JsonDeserialize(as = ImmutableJsonObj.class)
public interface JsonObj extends Obj {

    ObjType TYPE = CustomObjType.customObjType("json", "j", JsonObj.class);

    @Override
    @JsonIgnore
    default ObjType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A wrapper for the actual JSON object, to capture type information.
     */
    @JsonUnwrapped
    JsonBean bean();

    @Value.Derived
    @JsonIgnore
    @Nullable
    default <T> T bean(Class<T> expectedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Immutable
    @JsonSerialize(as = ImmutableJsonBean.class)
    @JsonDeserialize(as = ImmutableJsonBean.class)
    interface JsonBean {

        @JsonProperty("t")
        String type();

        @JsonProperty("o")
        @JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.EXTERNAL_PROPERTY, property = "t", visible = true)
        @Nullable
        Object object();
    }

    static JsonObj json(ObjId id, long referenced, @Nonnull Object bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JsonObj json(ObjId id, long referenced, Class<?> type, @Nullable Object bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JsonObj json(ObjId id, long referenced, String type, @Nullable Object bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
