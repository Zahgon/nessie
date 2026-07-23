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

import static com.google.common.base.Preconditions.checkState;
import static java.util.Objects.requireNonNull;
import static org.apache.avro.Schema.Type.UNION;
import com.google.common.base.CaseFormat;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.avro.LogicalType;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericDatumReader;
import org.apache.avro.generic.GenericDatumWriter;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.Encoder;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionFieldSummary;

public final class Avro {

    private Avro() {
    }

    public static AvroBundle bundleFor(int specVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final byte[] MAGIC_BYTES = new byte[] { (byte) 0xC2, (byte) 0x01 };

    private static AvroTyped<GenericRecord> genericRecordHandler() {
        return new AvroTyped<GenericRecord>() {

            @SuppressWarnings({ "rawtypes", "unchecked" })
            @Override
            public void write(Encoder encoder, GenericRecord object, Schema writeSchema) throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings({ "rawtypes", "unchecked" })
            @Override
            public GenericRecord read(Decoder decoder, Schema schema) throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void prefix(OutputStream output) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Schema schema() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Schema schema(InputStream input) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Schema writeSchema(AvroReadWriteContext readWriteContext) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public AvroField field(int index) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean handles(Class<?> type) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    private static final class AvroLazyInit {

        private static final AvroBundle FORMAT_V1;

        private static final AvroBundle FORMAT_V2;

        static {
            FORMAT_V1 = new Bundle().loadAvroSchema("v1/partition_summary", IcebergPartitionFieldSummary.class, IcebergPartitionFieldSummary.Builder.class, IcebergPartitionFieldSummary::builder).loadAvroSchema("v1/manifest_entry_data_file", IcebergDataFile.class, IcebergDataFile.Builder.class, IcebergDataFile::builder).loadAvroSchema("v1/manifest_entry", IcebergManifestEntry.class, IcebergManifestEntry.Builder.class, IcebergManifestEntry::builder).loadAvroSchema("v1/manifest_file", IcebergManifestFile.class, IcebergManifestFile.Builder.class, IcebergManifestFile::builder);
            FORMAT_V2 = new Bundle().loadAvroSchema("v2/partition_summary", IcebergPartitionFieldSummary.class, IcebergPartitionFieldSummary.Builder.class, IcebergPartitionFieldSummary::builder).loadAvroSchema("v2/manifest_entry_data_file", IcebergDataFile.class, IcebergDataFile.Builder.class, IcebergDataFile::builder).loadAvroSchema("v2/manifest_entry", IcebergManifestEntry.class, IcebergManifestEntry.Builder.class, IcebergManifestEntry::builder).loadAvroSchema("v2/manifest_file", IcebergManifestFile.class, IcebergManifestFile.Builder.class, IcebergManifestFile::builder);
        }
    }

    private static class Bundle implements AvroBundle {

        private final List<AvroTyped<?>> knownSchema;

        private Bundle() {
            this.knownSchema = new ArrayList<>();
        }

        @SuppressWarnings("unchecked")
        @Override
        public <T> AvroTyped<T> lookupSchema(Class<T> entityType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AvroTyped<IcebergManifestFile> schemaManifestFile() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AvroTyped<IcebergManifestEntry> schemaManifestEntry() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final Converter<String, String> GETTER_SETTER = CaseFormat.LOWER_UNDERSCORE.converterTo(CaseFormat.LOWER_CAMEL);

        <E, B> Bundle loadAvroSchema(String name, Class<? extends E> entityType, Class<? extends B> builderType, Supplier<? extends B> builderCreator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static byte[] manifestFilePrefix(Schema schema) {
            // See org.apache.iceberg.avro.AvroEncoderUtil.encode
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            try (DataOutputStream dataOutput = new DataOutputStream(output)) {
                dataOutput.write(MAGIC_BYTES);
                dataOutput.writeUTF(schema.toString());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return output.toByteArray();
        }

        private static <E, B> AvroSchema<E, B> buildAvroSchema(String name, Schema schema, Class<? extends E> entityType, Class<? extends B> builderType, byte[] prefix, Supplier<? extends B> builderCreator, AvroBundle bundle) {
            try {
                MethodHandles.Lookup lookup = MethodHandles.lookup();
                List<Schema.Field> schemaFields = schema.getFields();
                AvroField[] fields = new AvroField[schemaFields.size()];
                for (int i = 0; i < fields.length; i++) {
                    Schema.Field schemaField = schemaFields.get(i);
                    String getterSetterName = requireNonNull(GETTER_SETTER.convert(schemaField.name()));
                    Method getter = entityType.getMethod(getterSetterName);
                    Type fieldType = getter.getGenericReturnType();
                    Schema fieldSchema = schemaField.schema();
                    Schema.Type fieldSchemType = fieldSchema.getType();
                    if (fieldSchemType == UNION) {
                        List<Schema> types = fieldSchema.getTypes();
                        if (types.size() == 2 && types.get(0).getType() == Schema.Type.NULL) {
                            fieldSchemType = types.get(1).getType();
                        } else {
                            throw new IllegalArgumentException("Unsupported UNION with in field " + schemaField.schema());
                        }
                    }
                    Class<?> rawFieldType;
                    if (fieldType instanceof ParameterizedType parameterizedType) {
                        rawFieldType = (Class<?>) parameterizedType.getRawType();
                    } else {
                        rawFieldType = (Class<?>) fieldType;
                    }
                    boolean isJavaMap = Map.class.isAssignableFrom(rawFieldType);
                    boolean isSchemaArray = fieldSchemType == Schema.Type.ARRAY;
                    Class<?> setterType;
                    if (isSchemaArray && !isJavaMap) {
                        setterType = Iterable.class;
                    } else {
                        setterType = rawFieldType;
                    }
                    Method setter;
                    // TODO adopt collection reading using the `add*()` / `put*()` methods on the builders
                    //
                    // if (Collection.class.isAssignableFrom(setterType)
                    //    || Iterable.class.isAssignableFrom(setterType)) {
                    //  Class<?> elementType = (Class<?>) parameterizedType.getActualTypeArguments()[0];
                    //
                    //  elementType = asPrimitiveType(elementType);
                    //
                    //  setter =
                    //      builderType.getMethod(
                    //          "add"
                    //              + Character.toUpperCase(getterSetterName.charAt(0))
                    //              + getterSetterName.substring(1),
                    //          elementType);
                    // } else if (isJavaMap) {
                    //  Class<?> keyType = (Class<?>) parameterizedType.getActualTypeArguments()[0];
                    //  Class<?> valueType = (Class<?>) parameterizedType.getActualTypeArguments()[1];
                    //
                    //  keyType = asPrimitiveType(keyType);
                    //  valueType = asPrimitiveType(valueType);
                    //
                    //  setter =
                    //      builderType.getMethod(
                    //          "put"
                    //              + Character.toUpperCase(getterSetterName.charAt(0))
                    //              + getterSetterName.substring(1),
                    //          keyType,
                    //          valueType);
                    // } else {
                    //  setter = builderType.getMethod(getterSetterName, setterType);
                    // }
                    setter = builderType.getMethod(getterSetterName, setterType);
                    MethodHandle getterMethod = lookup.unreflect(getter);
                    MethodHandle setterMethod = lookup.unreflect(setter);
                    fields[i] = new AvroField(schemaField.name(), fieldSchema, fieldType, getterMethod, setterMethod, bundle);
                }
                MethodHandle builderBuild = lookup.findVirtual(builderType, "build", MethodType.methodType(entityType));
                return new AvroSchema<>(schema, fields, prefix, entityType, builderCreator, builder -> {
                    try {
                        @SuppressWarnings("unchecked")
                        E entity = (E) builderBuild.bindTo(builder).invoke();
                        return entity;
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                });
            } catch (Exception e) {
                throw new RuntimeException("Failed to setup Avro schema mapping for " + name, e);
            }
        }

        private static Schema loadSchema(String name) {
            String resourceName = String.format("org/projectnessie/catalog/formats/iceberg/%s.avro.json", name);
            try {
                ClassLoader classLoader = AvroLazyInit.class.getClassLoader();
                URL url = classLoader.getResource(resourceName);
                if (url == null) {
                    throw new RuntimeException("Avro schema JSON " + resourceName + " missing on class path");
                }
                URLConnection urlConnection = url.openConnection();
                try (InputStream input = new BufferedInputStream(urlConnection.getInputStream())) {
                    // Cannot reuse the parser instance, because it keeps state
                    Schema.Parser schemaParser = new Schema.Parser().setValidateDefaults(true);
                    return schemaParser.parse(input);
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to load Avro schema JSON " + resourceName, e);
            }
        }
    }

    private static final Schema NULL_SCHEMA = Schema.create(Schema.Type.NULL);

    public static Schema avroNullable(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOptionSchema(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String makeCompatibleName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean validAvroName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String sanitize(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String sanitize(char character) {
        if (Character.isDigit(character)) {
            return "_" + character;
        }
        return "_x" + Integer.toHexString(character).toUpperCase(Locale.ROOT);
    }

    public static int decimalRequiredBytes(int precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int[] MAX_PRECISION = new int[24];

    private static final int[] REQUIRED_LENGTH = new int[40];

    static {
        // for each length, calculate the max precision
        for (int len = 0; len < MAX_PRECISION.length; len += 1) {
            MAX_PRECISION[len] = (int) Math.floor(Math.log10(Math.pow(2, 8 * len - 1) - 1));
        }
        // for each precision, find the first length that can hold it
        for (int precision = 0; precision < REQUIRED_LENGTH.length; precision += 1) {
            REQUIRED_LENGTH[precision] = -1;
            for (int len = 0; len < MAX_PRECISION.length; len += 1) {
                // find the first length that can hold the precision
                if (precision <= MAX_PRECISION[len]) {
                    REQUIRED_LENGTH[precision] = len;
                    break;
                }
            }
            if (REQUIRED_LENGTH[precision] < 0) {
                throw new IllegalStateException("Could not find required length for precision " + precision);
            }
        }
    }

    public static class LogicalMap extends LogicalType {

        static final String NAME = "map";

        private static final LogicalMap INSTANCE = new LogicalMap();

        public static LogicalMap logicalMap() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private LogicalMap() {
            super(NAME);
        }

        @Override
        public void validate(Schema schema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
