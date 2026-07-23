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
package org.projectnessie.catalog.formats.iceberg.manifest;

import static java.util.Objects.requireNonNull;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionFieldSummary.icebergPartitionFieldSummary;
import static org.projectnessie.catalog.formats.iceberg.types.IcebergStructType.FIELD_ID_PROP;
import java.util.List;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionField;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionFieldSummary;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSchema;
import org.projectnessie.catalog.formats.iceberg.types.IcebergType;

public class IcebergColumnStatsCollector {

    private final IcebergPartitionSpec partitionSpec;

    private int deletedDataFilesCount;

    private long deletedRowsCount;

    private int addedDataFilesCount;

    private long addedRowsCount;

    private int existingDataFilesCount;

    private long existingRowsCount;

    private final PartitionFieldSummaryBuilder[] summary;

    public IcebergColumnStatsCollector(IcebergSchema schema, IcebergPartitionSpec partitionSpec) {
        this.partitionSpec = partitionSpec;
        List<IcebergPartitionField> partitionFields = partitionSpec.fields();
        summary = new PartitionFieldSummaryBuilder[partitionFields.size()];
        for (int i = 0; i < summary.length; i++) {
            IcebergPartitionField field = partitionFields.get(i);
            summary[i] = new PartitionFieldSummaryBuilder(field.type(schema), field.fieldId());
        }
    }

    public void addManifestEntry(IcebergManifestEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addToManifestFileBuilder(IcebergManifestFile.Builder manifestFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("UnusedVariable")
    private static final class PartitionFieldSummaryBuilder {

        final IcebergType type;

        final int fieldId;

        long nullValueCount;

        long nanValueCount;

        long valueCount;

        Object lowerBound;

        Object upperBound;

        PartitionFieldSummaryBuilder(IcebergType type, int fieldId) {
            this.type = type;
            this.fieldId = fieldId;
        }

        IcebergPartitionFieldSummary asSummary() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Boolean containsNan() {
            return nanValueCount > 0 ? true : null;
        }

        private byte[] lowerBoundBytes() {
            Object lower = lowerBound;
            return lower != null ? type.serializeSingleValue(lower) : null;
        }

        private byte[] upperBoundBytes() {
            Object upper = upperBound;
            return upper != null ? type.serializeSingleValue(upper) : null;
        }
    }
}
