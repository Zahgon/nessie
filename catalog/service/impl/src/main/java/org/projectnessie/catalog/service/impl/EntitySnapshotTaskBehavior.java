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

import static java.time.temporal.ChronoUnit.MINUTES;
import static java.time.temporal.ChronoUnit.SECONDS;
import static org.projectnessie.nessie.tasks.api.TaskState.failureState;
import static org.projectnessie.nessie.tasks.api.TaskState.retryableErrorState;
import static org.projectnessie.nessie.tasks.api.TaskState.runningState;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import org.projectnessie.catalog.files.api.BackendExceptionMapper;
import org.projectnessie.catalog.service.objtypes.EntitySnapshotObj;
import org.projectnessie.nessie.tasks.api.TaskBehavior;
import org.projectnessie.nessie.tasks.api.TaskState;
import org.projectnessie.versioned.storage.common.persist.ObjType;

final class EntitySnapshotTaskBehavior implements TaskBehavior<EntitySnapshotObj, EntitySnapshotObj.Builder> {

    private final BackendExceptionMapper exceptionMapper;

    private final Duration retryAfterThrottled;

    EntitySnapshotTaskBehavior(BackendExceptionMapper exceptionMapper, Duration retryAfterThrottled) {
        this.exceptionMapper = exceptionMapper;
        this.retryAfterThrottled = retryAfterThrottled;
    }

    @Override
    public Throwable stateAsException(EntitySnapshotObj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant performRunningStateUpdateAt(Clock clock, EntitySnapshotObj running) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskState runningTaskState(Clock clock, EntitySnapshotObj running) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntitySnapshotObj.Builder newObjBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjType objType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Instant retryAfter(Clock clock) {
        return clock.instant().plus(retryAfterThrottled);
    }

    @Override
    public TaskState asErrorTaskState(Clock clock, EntitySnapshotObj base, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
