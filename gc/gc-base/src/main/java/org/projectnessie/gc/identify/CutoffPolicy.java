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
package org.projectnessie.gc.identify;

import jakarta.annotation.Nonnull;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Locale;

/**
 * Defines the cutoff point for a reference, which can be a fixed timestamp, a number of commits to
 * retain, a combination of both or none to retain everything.
 */
@FunctionalInterface
public interface CutoffPolicy {

    Instant NO_TIMESTAMP = Instant.MAX;

    @SuppressWarnings("ClassInitializationDeadlock")
    CutoffPolicy NONE = new NoneCutoffPolicy();

    default Instant timestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isCutoff(@Nonnull Instant commitTime, int numCommits);

    static CutoffPolicy atTimestamp(@Nonnull Instant cutoffTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CutoffPolicy numCommits(int commits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CutoffPolicy parseStringToCutoffPolicy(String value, ZonedDateTime cutoffPolicyRefTime) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
