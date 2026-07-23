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
package org.projectnessie.catalog.formats.iceberg.types;

import static org.projectnessie.catalog.formats.iceberg.manifest.Avro.LogicalMap.logicalMap;
import static org.projectnessie.catalog.formats.iceberg.manifest.Avro.avroNullable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.apache.avro.JsonProperties;
import org.apache.avro.Schema;
import org.immutables.value.Value;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
@JsonSerialize(as = ImmutableIcebergMapType.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableIcebergMapType.class)
@JsonDeserialize(as = ImmutableIcebergMapType.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableIcebergMapType.class)
@JsonNaming(PropertyNamingStrategies.KebabCaseStrategy.class)
@tools.jackson.databind.annotation.JsonNaming(tools.jackson.databind.PropertyNamingStrategies.KebabCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({ "type", "keyId", "key", "valueId", "value", "valueRequired" })
@JsonTypeName(IcebergMapType.TYPE_NAME)
public interface IcebergMapType extends IcebergComplexType {

    String KEY_ID_PROP = "key-id";

    String VALUE_ID_PROP = "value-id";

    String TYPE_NAME = "map";

    @Override
    @Value.Default
    default String type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int keyId();

    IcebergType key();

    int valueId();

    IcebergType value();

    boolean valueRequired();

    @Override
    @Value.NonAttribute
    default Schema avroSchema(int fieldId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Builder {

        @CanIgnoreReturnValue
        Builder clear();

        @CanIgnoreReturnValue
        Builder from(IcebergType instance);

        @CanIgnoreReturnValue
        Builder type(String type);

        @CanIgnoreReturnValue
        Builder keyId(int keyId);

        @CanIgnoreReturnValue
        Builder key(IcebergType key);

        @CanIgnoreReturnValue
        Builder valueId(int valueId);

        @CanIgnoreReturnValue
        Builder value(IcebergType value);

        @CanIgnoreReturnValue
        Builder valueRequired(boolean valueRequired);

        org.projectnessie.catalog.formats.iceberg.types.IcebergMapType build();
    }
}
