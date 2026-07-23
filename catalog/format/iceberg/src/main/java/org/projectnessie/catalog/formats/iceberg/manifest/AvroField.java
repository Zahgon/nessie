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
package org.projectnessie.catalog.formats.iceberg.manifest;

import static com.google.common.base.Preconditions.checkArgument;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.apache.avro.Schema;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.Encoder;

public final class AvroField {

    private final String name;

    private final Schema schema;

    private final Type type;

    private final MethodHandle getter;

    private final MethodHandle setter;

    private final FieldReader fieldReader;

    private final FieldWriter fieldWriter;

    AvroField(String name, Schema schema, Type type, MethodHandle getter, MethodHandle setter, AvroBundle bundle) {
        this.name = name;
        this.schema = schema;
        this.type = type;
        this.getter = getter;
        this.setter = setter;
        this.fieldReader = fieldReaderFunction(schema, type, bundle);
        this.fieldWriter = fieldWriterFunction(schema, type, bundle);
    }

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Schema schema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object valueFrom(Object entityInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <B> void valueTo(B builderInstance, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface FieldReader {

        Object read(Decoder decoder, Schema schema) throws IOException;
    }

    static Object readNull(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readBoolean(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readInt(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readLong(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readFloat(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readDouble(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readString(Decoder decoder, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static FieldReader readStringEnum(Class<? extends Enum> type) {
        return (decoder, readSchema) -> {
            checkReadSchema(readSchema, Schema.Type.STRING);
            String enumName = decoder.readString().toUpperCase(Locale.ROOT);
            return Enum.valueOf(type, enumName);
        };
    }

    static Object readByteBuffer(Decoder decoder, @SuppressWarnings("unused") Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ByteBufferBackingArray")
    static Object readByteArray(Decoder decoder, @SuppressWarnings("unused") Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readFixed(Decoder decoder, @SuppressWarnings("unused") Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readMap(Decoder decoder, Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldReader readList(FieldReader elementReader, Schema elementSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    static Object readListElements(FieldReader elementReader, Decoder decoder, Schema elementSchema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readUnion(Decoder decoder, Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readEnum(Decoder decoder, Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object read(Decoder decoder, Schema fieldSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static FieldReader readArrayMapRecord(Schema elementType, Type keyType, Type valueType, AvroBundle bundle) {
        Schema keySchema = elementType.getField("key").schema();
        FieldReader keyReader = fieldReaderFunction(keySchema, keyType, bundle);
        Schema valueSchema = elementType.getField("value").schema();
        FieldReader valueReader = fieldReaderFunction(valueSchema, valueType, bundle);
        return (decoder, schema) -> {
            checkReadSchema(schema, Schema.Type.ARRAY);
            // TODO use to the `Builder.put*()` method instead of an intermediate map
            Map map = new HashMap();
            for (long chunkLength = decoder.readArrayStart(); chunkLength != 0; chunkLength = decoder.arrayNext()) {
                for (long idx = 0; idx < chunkLength; idx++) {
                    Object key = keyReader.read(decoder, keySchema);
                    Object value = valueReader.read(decoder, valueSchema);
                    map.put(key, value);
                }
            }
            return map;
        };
    }

    private static FieldReader readNullable(Schema schema, Type type, boolean nullFirst, AvroBundle bundle) {
        FieldReader reader = fieldReaderFunction(schema, type, bundle);
        int nullIndex = nullFirst ? 0 : 1;
        int valueIndex = nullFirst ? 1 : 0;
        return (decoder, readSchema) -> {
            checkReadSchema(readSchema, Schema.Type.UNION);
            int index = decoder.readIndex();
            if (index == nullIndex) {
                decoder.readNull();
                return null;
            } else {
                return reader.read(decoder, readSchema.getTypes().get(valueIndex));
            }
        };
    }

    private static FieldReader readIntEnum(Class<? extends Enum<?>> type) {
        Enum<?>[] enumValues = type.getEnumConstants();
        return (decoder, readSchema) -> {
            checkReadSchema(readSchema, Schema.Type.INT);
            int enumOrdinal = decoder.readInt();
            // TODO add some bounds check
            return enumValues[enumOrdinal];
        };
    }

    private static void checkReadSchema(Schema readSchema, Schema.Type schemaType) {
        checkArgument(readSchema.getType() == schemaType, "Avro schema types differ, expected %s but reading %s", schemaType, readSchema.getType());
    }

    static FieldReader fieldReaderFunction(Schema schema, Type type, AvroBundle bundle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface FieldWriter {

        void write(Encoder encoder, Object value) throws IOException;
    }

    public void write(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeNull(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeBoolean(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeInt(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("EnumOrdinal")
    static void writeIntEnum(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeLong(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeFloat(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeDouble(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeString(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeStringEnum(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeByteBuffer(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeByteArray(Encoder encoder, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeFixed(Encoder encoder, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeMap(Encoder encoder, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldWriter writeList(FieldWriter elementWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeListElements(FieldWriter elementWriter, Encoder encoder, Collection<?> elements) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeUnion(Encoder encoder, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeEnum(Encoder encoder, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    private static FieldWriter writeArrayMapRecord(Schema elementType, Type keyType, Type valueType, AvroBundle bundle) {
        FieldWriter keyWriter = fieldWriterFunction(elementType.getField("key").schema(), keyType, bundle);
        FieldWriter valueWriter = fieldWriterFunction(elementType.getField("value").schema(), valueType, bundle);
        FieldWriter elementWriter = (encoder, value) -> {
            Map.Entry entry = (Map.Entry) value;
            keyWriter.write(encoder, entry.getKey());
            valueWriter.write(encoder, entry.getValue());
        };
        return (encoder, value) -> {
            Map map = (Map) value;
            Set entries = map.entrySet();
            writeListElements(elementWriter, encoder, entries);
        };
    }

    private static FieldWriter writeNullable(Schema schema, Type type, boolean nullFirst, AvroBundle bundle) {
        FieldWriter writer = fieldWriterFunction(schema, type, bundle);
        int nullIndex = nullFirst ? 0 : 1;
        int valueIndex = nullFirst ? 1 : 0;
        return (encoder, value) -> {
            if (value == null) {
                encoder.writeIndex(nullIndex);
                encoder.writeNull();
            } else {
                encoder.writeIndex(valueIndex);
                writer.write(encoder, value);
            }
        };
    }

    static FieldWriter fieldWriterFunction(Schema schema, Type type, AvroBundle bundle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
