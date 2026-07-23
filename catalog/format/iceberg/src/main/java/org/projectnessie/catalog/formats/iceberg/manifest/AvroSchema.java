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
import static com.google.common.base.Preconditions.checkState;
import static java.util.function.Function.identity;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.apache.avro.Schema;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.Encoder;

final class AvroSchema<E, B> implements AvroTyped<E> {

    private final Schema schema;

    private final AvroField[] fields;

    private final Map<String, AvroField> fieldsByName;

    private final byte[] prefix;

    private final Class<? extends E> entityType;

    private final Supplier<? extends B> builderCreator;

    private final Function<B, E> builderBuild;

    // TODO Optimizations:
    //  - re-use the builder instance (some externally provided context)
    //  - use immutable's `add*()` + `put*()` functions to prevent unnecessary collection instances
    AvroSchema(Schema schema, AvroField[] fields, byte[] prefix, Class<? extends E> entityType, Supplier<? extends B> builderCreator, Function<B, E> builderBuild) {
        this.schema = schema;
        this.fields = fields;
        this.fieldsByName = Arrays.stream(fields).collect(Collectors.toMap(AvroField::name, identity()));
        this.prefix = prefix;
        this.entityType = entityType;
        this.builderCreator = builderCreator;
        this.builderBuild = builderBuild;
    }

    @Override
    public boolean handles(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Schema writeSchema(AvroReadWriteContext readWriteContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Schema clonePartly(Schema schema, Set<String> updatedPaths, Map<String, Schema> overrides, String path) {
        List<Schema.Field> schemaFields = schema.getFields();
        List<Schema.Field> newFields = new ArrayList<>(schemaFields.size());
        for (Schema.Field field : schemaFields) {
            String fullName = path + field.name();
            Schema override = overrides.get(fullName);
            Schema.Field newField;
            if (override != null) {
                newField = new Schema.Field(field.name(), override, field.doc(), field.defaultVal(), field.order());
                field.getObjectProps().forEach(newField::addProp);
            } else if (updatedPaths.contains(fullName)) {
                Schema newSchema = clonePartly(field.schema(), updatedPaths, overrides, fullName + '.');
                newField = new Schema.Field(field, newSchema);
            } else {
                newField = new Schema.Field(field, field.schema());
            }
            newFields.add(newField);
        }
        Schema newSchema = Schema.createRecord(schema.getName(), schema.getDoc(), schema.getNamespace(), schema.isError(), newFields);
        schema.getObjectProps().forEach(newSchema::addProp);
        schema.getAliases().forEach(newSchema::addAlias);
        return newSchema;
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
    public AvroField field(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prefix(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(Encoder encoder, E object, Schema schema) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E read(Decoder decoder, Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
