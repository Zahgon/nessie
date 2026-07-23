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
package org.projectnessie.model.metadata;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class GenericContentMetadataSerialization {

    static final class GenericContentMetadataSerializer extends JsonSerializer<GenericContentMetadata> {

        @Override
        public void serializeWithType(GenericContentMetadata value, JsonGenerator gen, SerializerProvider serializers, TypeSerializer typeSer) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(GenericContentMetadata value, JsonGenerator gen, SerializerProvider serializers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class GenericContentMetadataDeserializer extends JsonDeserializer<GenericContentMetadata> {

        @Override
        public GenericContentMetadata deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class GenericContentMetadataSerializer3 extends tools.jackson.databind.ValueSerializer<GenericContentMetadata> {

        @Override
        public void serializeWithType(GenericContentMetadata value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext serializers, tools.jackson.databind.jsontype.TypeSerializer typeSer) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(GenericContentMetadata value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext serializers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class GenericContentMetadataDeserializer3 extends tools.jackson.databind.ValueDeserializer<GenericContentMetadata> {

        @Override
        public GenericContentMetadata deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private GenericContentMetadata fromMap(Map<?, ?> all) {
            Map<String, Object> attributes = new LinkedHashMap<>();
            all.forEach((key, value) -> attributes.put(key.toString(), value));
            Object variant = attributes.remove("variant");
            if (variant == null) {
                variant = "UNKNOWN_VARIANT";
            }
            return GenericContentMetadata.genericContentMetadata(variant.toString(), attributes);
        }
    }
}
