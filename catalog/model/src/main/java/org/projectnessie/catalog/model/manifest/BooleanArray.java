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
package org.projectnessie.catalog.model.manifest;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.io.IOException;
import java.util.Objects;

/**
 * Compressed-encoded array holding nullable {@link Boolean}s using 2 bits to encode the three
 * possible values {@code null}, {@code Boolean.FALSE} and {@code Boolean.TRUE}.
 *
 * <p>This implementation
 */
@JsonSerialize(using = BooleanArray.BooleanArraySerializer.class)
@tools.jackson.databind.annotation.JsonSerialize(using = BooleanArray.BooleanArraySerializer3.class)
@JsonDeserialize(using = BooleanArray.BooleanArrayDeserializer.class)
@tools.jackson.databind.annotation.JsonDeserialize(using = BooleanArray.BooleanArrayDeserializer3.class)
public final class BooleanArray {

    private final byte[] data;

    public BooleanArray(byte[] data) {
        this.data = Objects.requireNonNull(data);
    }

    public BooleanArray(int capacity) {
        int arrayLength = (capacity >> 2) + ((capacity & 3) != 0 ? 1 : 0);
        this.data = new byte[arrayLength];
    }

    public byte[] bytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int index, Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int arrayIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte maskForIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte encodedForIndex(int index, Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Boolean decodedForIndex(int index, byte el) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte encodeBoolean(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Boolean decodeBoolean(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int shiftForIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BooleanArray nullIfAllElementsNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class BooleanArrayDeserializer extends JsonDeserializer<BooleanArray> {

        @Override
        public BooleanArray deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final class BooleanArraySerializer extends JsonSerializer<BooleanArray> {

        @Override
        public void serialize(BooleanArray value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final class BooleanArrayDeserializer3 extends tools.jackson.databind.ValueDeserializer<BooleanArray> {

        @Override
        public BooleanArray deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final class BooleanArraySerializer3 extends tools.jackson.databind.ValueSerializer<BooleanArray> {

        @Override
        public void serialize(BooleanArray value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext serializers) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
