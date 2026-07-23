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
package org.projectnessie.catalog.formats.iceberg.meta;

import static com.google.common.base.Preconditions.checkState;
import static java.util.Collections.emptyList;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergNestedField.nestedField;
import static org.projectnessie.catalog.formats.iceberg.types.IcebergType.structType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.List;
import org.apache.avro.Schema;
import org.projectnessie.catalog.formats.iceberg.types.IcebergStructType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergType;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
@JsonSerialize(as = ImmutableIcebergPartitionSpec.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableIcebergPartitionSpec.class)
@JsonDeserialize(as = ImmutableIcebergPartitionSpec.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableIcebergPartitionSpec.class)
@JsonNaming(PropertyNamingStrategies.KebabCaseStrategy.class)
@tools.jackson.databind.annotation.JsonNaming(tools.jackson.databind.PropertyNamingStrategies.KebabCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public interface IcebergPartitionSpec {

    int INITIAL_SPEC_ID = 0;

    int MIN_PARTITION_ID = 1000;

    static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergPartitionSpec partitionSpec(int specId, List<IcebergPartitionField> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    IcebergPartitionSpec UNPARTITIONED_SPEC = partitionSpec(0, emptyList());

    static IcebergPartitionSpec unpartitioned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int specId();

    IcebergPartitionSpec withSpecId(int specId);

    List<IcebergPartitionField> fields();

    // TODO move this elsewhere and memoize the constructed Avro-Schemas, at least temporarily, which
    //  is useful when generating many manifest-files. See IcebergManifestFileWriter &
    //  IcebergManifestListWriter
    default Schema avroSchema(IcebergSchema schema, String recordName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean compatibleWith(IcebergPartitionSpec other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    interface Builder {

        @CanIgnoreReturnValue
        Builder clear();

        @CanIgnoreReturnValue
        Builder from(IcebergPartitionSpec instance);

        @CanIgnoreReturnValue
        Builder specId(int specId);

        @CanIgnoreReturnValue
        Builder addField(IcebergPartitionField element);

        @CanIgnoreReturnValue
        Builder addFields(IcebergPartitionField... elements);

        @CanIgnoreReturnValue
        Builder fields(Iterable<? extends IcebergPartitionField> elements);

        @CanIgnoreReturnValue
        Builder addAllFields(Iterable<? extends IcebergPartitionField> elements);

        IcebergPartitionSpec build();
    }
}
