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
package org.projectnessie.gc.iceberg.mocks;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.apache.iceberg.ManifestContent;
import org.apache.iceberg.Snapshot;
import org.apache.iceberg.io.FileIO;
import org.immutables.value.Value;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

/**
 * Generates mocked <em>Iceberg table metadata</em> objects based on a bunch of parameters.
 *
 * <p>Parameters define the number of snapshots and the number of {@link ManifestContent#DATA} and
 * {@link ManifestContent#DELETES} manifests for each snapshot, using {@link
 * Snapshot#manifestListLocation()}.
 *
 * <p>Also generates the appropriate {@link org.apache.iceberg.ManifestEntry}s for {@link
 * Snapshot#addedDataFiles(FileIO)} and {@link Snapshot#removedDeleteFiles(FileIO)}.
 */
@Value.Immutable
public abstract class MockTableMetadata {

    public static final int FORMAT_VERSION = 2;

    public static MockTableMetadata empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    public JsonNode jsonNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract List<MockSnapshot> snapshots();

    @Value.Default
    public List<MockSchema> schemas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public List<MockSortOrder> sortOrders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public List<MockPartitionSpec> partitionSpecs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void schemas(ArrayNode schemas) {
        for (MockSchema schema : schemas()) {
            schemas.add(schema.jsonNode());
        }
    }

    private void partitionSpecs(ArrayNode partitionSpecs) {
        for (MockPartitionSpec partitionSpec : partitionSpecs()) {
            partitionSpecs.add(partitionSpec.jsonNode());
        }
    }

    private void sortOrders(ArrayNode sortOrders) {
        for (MockSortOrder sortOrder : sortOrders()) {
            sortOrders.add(sortOrder.jsonNode());
        }
    }

    private void snapshots(ArrayNode snapshots) {
        for (MockSnapshot snapshot : snapshots()) {
            snapshots.add(snapshot.jsonNode());
        }
    }

    @Value.Default
    public long currentSnapshotId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int defaultSortOrderId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int lastPartitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int defaultSpecId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int currentSchemaId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int lastColumnId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long lastUpdatedMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public int lastSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract String location();

    @Value.Default
    public String tableUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MockPartitionSpec partitionSpec(int partitionSpecId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MockSchema schema(int schemaId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
