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

import static org.projectnessie.gc.iceberg.mocks.IcebergFileIOMocking.dataFileBase;
import static org.projectnessie.gc.iceberg.mocks.IcebergFileIOMocking.manifestFileLocation;
import jakarta.annotation.Nullable;
import java.util.stream.Stream;
import org.apache.iceberg.io.OutputFile;
import org.immutables.value.Value;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

@Value.Immutable
public abstract class MockSnapshot {

    @Value.Lazy
    public JsonNode jsonNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public abstract String manifestListLocation();

    @Value.Default
    public long sequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long snapshotId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public long timestampMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public String summaryOperation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void summary(ObjectNode summary) {
        summary.put("operation", summaryOperation());
    }

    @Value.Default
    public MockPartitionSpec partitionSpec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public MockSchema schema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract String tableUuid();

    @Value.Auxiliary
    public Stream<MockManifestFile> manifestFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void generateManifestList(OutputFile output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
