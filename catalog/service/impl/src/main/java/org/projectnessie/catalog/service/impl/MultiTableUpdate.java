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
package org.projectnessie.catalog.service.impl;

import static com.google.common.base.Preconditions.checkState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps;
import org.projectnessie.catalog.model.snapshot.NessieEntitySnapshot;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.CommitResponse;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ImmutableOperations;
import org.projectnessie.model.Operation;
import org.projectnessie.services.spi.TreeService;
import org.projectnessie.versioned.RequestMeta.RequestMetaBuilder;

/**
 * Maintains state across all individual updates of a commit.
 */
final class MultiTableUpdate {

    private final TreeService treeService;

    private final ImmutableOperations.Builder operations;

    private final List<SingleTableUpdate> tableUpdates = new ArrayList<>();

    private final List<String> storedLocations = new ArrayList<>();

    private Map<ContentKey, String> addedContentsMap;

    private Branch targetBranch;

    private boolean committed;

    private final RequestMetaBuilder requestMeta;

    MultiTableUpdate(TreeService treeService, Branch target, RequestMetaBuilder requestMeta) {
        this.treeService = treeService;
        this.operations = ImmutableOperations.builder();
        this.targetBranch = target;
        this.requestMeta = requestMeta;
    }

    ImmutableOperations.Builder operations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    MultiTableUpdate commit() throws NessieConflictException, NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Branch targetBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<ContentKey, String> addedContentsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<SingleTableUpdate> tableUpdates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<String> storedLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addUpdate(ContentKey key, SingleTableUpdate singleTableUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addStoredLocation(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SingleTableUpdate {

        final NessieEntitySnapshot<?> snapshot;

        final Content content;

        final ContentKey key;

        final Set<CatalogOps> catalogOps;

        SingleTableUpdate(NessieEntitySnapshot<?> snapshot, Content content, ContentKey key, Set<CatalogOps> catalogOps) {
            this.snapshot = snapshot;
            this.content = content;
            this.key = key;
            this.catalogOps = catalogOps;
        }
    }
}
