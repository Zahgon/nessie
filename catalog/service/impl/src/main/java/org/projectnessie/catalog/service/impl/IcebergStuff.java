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
package org.projectnessie.catalog.service.impl;

import static java.util.concurrent.CompletableFuture.completedStage;
import static org.projectnessie.catalog.service.impl.EntitySnapshotTaskRequest.entitySnapshotTaskRequest;
import static org.projectnessie.catalog.service.impl.Util.nessieIdToObjId;
import jakarta.annotation.Nonnull;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import org.projectnessie.catalog.files.api.ObjectIO;
import org.projectnessie.catalog.model.snapshot.NessieEntitySnapshot;
import org.projectnessie.catalog.model.snapshot.NessieTableSnapshot;
import org.projectnessie.catalog.model.snapshot.NessieViewSnapshot;
import org.projectnessie.catalog.service.objtypes.EntitySnapshotObj;
import org.projectnessie.model.Content;
import org.projectnessie.model.IcebergTable;
import org.projectnessie.model.IcebergView;
import org.projectnessie.nessie.tasks.api.TasksService;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// TODO give this class a better name
public class IcebergStuff {

    private static final Logger LOGGER = LoggerFactory.getLogger(IcebergStuff.class);

    private final ObjectIO objectIO;

    private final Persist persist;

    private final TasksService tasksService;

    private final EntitySnapshotTaskBehavior snapshotTaskBehavior;

    private final Executor executor;

    IcebergStuff(ObjectIO objectIO, Persist persist, TasksService tasksService, EntitySnapshotTaskBehavior snapshotTaskBehavior, Executor executor) {
        this.objectIO = objectIO;
        this.persist = persist;
        this.tasksService = tasksService;
        this.snapshotTaskBehavior = snapshotTaskBehavior;
        this.executor = executor;
    }

    public <S extends NessieEntitySnapshot<?>> CompletionStage<S> retrieveIcebergSnapshot(ObjId snapshotId, Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Nonnull
    private <S extends NessieEntitySnapshot<?>> CompletionStage<S> triggerIcebergSnapshot(EntitySnapshotTaskRequest snapshotTaskRequest) {
        // TODO Handle hash-collision - when entity-snapshot refers to a different(!) snapshot
        return tasksService.forPersist(persist).submit(snapshotTaskRequest).thenCompose(snapshotObj -> {
            NessieEntitySnapshot<?> entitySnapshot = snapshotObj.snapshot();
            if (entitySnapshot instanceof NessieTableSnapshot) {
                return completedStage((S) mapToTableSnapshot(snapshotObj));
            }
            if (entitySnapshot instanceof NessieViewSnapshot) {
                return completedStage((S) mapToViewSnapshot(snapshotObj));
            }
            throw new IllegalArgumentException("Unsupported snapshot type: " + snapshotObj.getClass().getSimpleName());
        });
    }

    @Nonnull
    public <S extends NessieEntitySnapshot<?>> CompletionStage<S> storeSnapshot(S snapshot, Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NessieTableSnapshot mapToTableSnapshot(@Nonnull EntitySnapshotObj snapshotObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NessieViewSnapshot mapToViewSnapshot(@Nonnull EntitySnapshotObj snapshotObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
