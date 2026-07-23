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
package org.projectnessie.server.catalog;

import io.micrometer.core.annotation.Counted;
import jakarta.inject.Singleton;
import org.projectnessie.nessie.tasks.service.impl.TaskServiceMetrics;

@Singleton
public class MonitoredTaskServiceMetrics implements TaskServiceMetrics {

    private static final String PREFIX = "nessie.tasks";

    @Override
    @Counted(PREFIX)
    public void startNewTaskController() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskAttempt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskAttemptFinalSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskAttemptFinalFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskAttemptRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskAttemptErrorRetry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskAttemptRecover() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskCreationRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskCreationUnhandled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskAttemptUnhandled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskRetryStateChangeSucceeded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskRetryStateChangeRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionResultRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionRetryableError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskExecutionFailureRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskExecutionUnhandled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskLossDetected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskLostReassigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskLostReassignRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskUpdateRunningState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskRunningStateUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskRunningStateUpdateRace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void taskRunningStateUpdateNoLongerRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskHasFinalFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Counted(PREFIX)
    public void taskHasFinalSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
