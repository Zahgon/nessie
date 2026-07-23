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
package org.projectnessie.catalog.formats.iceberg.nessie;

import static java.time.Instant.now;
import java.time.Instant;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateRequirement;
import org.projectnessie.catalog.model.snapshot.NessieViewSnapshot;
import org.projectnessie.model.ContentKey;

/**
 * Maintains state when applying {@linkplain IcebergMetadataUpdate Iceberg metadata updates} to a
 * {@linkplain org.projectnessie.catalog.model.snapshot.NessieViewSnapshot view snapshot}.
 *
 * <p>State includes:
 *
 * <ul>
 *   <li>Last {@linkplain IcebergMetadataUpdate.AddSchema added schema} id for {@link
 *       IcebergMetadataUpdate.SetCurrentSchema SetCurrentSchema}
 * </ul>
 */
public class IcebergViewMetadataUpdateState {

    private final NessieViewSnapshot.Builder builder;

    private final ContentKey key;

    private final boolean viewExists;

    private NessieViewSnapshot snapshot;

    private int lastAddedSchemaId = -1;

    private long lastAddedVersionId = -1;

    private final Set<Integer> addedSchemaIds = new HashSet<>();

    private final Set<Long> addedVersionIds = new HashSet<>();

    private final Set<CatalogOps> catalogOps = EnumSet.noneOf(CatalogOps.class);

    public IcebergViewMetadataUpdateState(NessieViewSnapshot snapshot, ContentKey key, boolean viewExists) {
        this.snapshot = snapshot;
        this.builder = NessieViewSnapshot.builder().from(snapshot);
        this.key = key;
        this.viewExists = viewExists;
    }

    public NessieViewSnapshot.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCatalogOp(CatalogOps op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<CatalogOps> catalogOps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NessieViewSnapshot snapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastAddedSchemaId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void schemaAdded(int schemaId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAddedSchema(int schemaId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long lastAddedVersionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void versionAdded(long versionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAddedVersion(long versionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IcebergViewMetadataUpdateState checkRequirements(List<IcebergUpdateRequirement> requirements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IcebergViewMetadataUpdateState applyUpdates(List<IcebergMetadataUpdate> updates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
