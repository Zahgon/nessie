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
package org.projectnessie.events.spi;

import java.time.Instant;
import java.util.function.Predicate;
import org.projectnessie.events.api.Event;

/**
 * A filter for events.
 *
 * <p>Filters can be combined using {@link #and(EventFilter...)}, {@link #or(EventFilter...)} and
 * {@link #not(EventFilter)}.
 */
@FunctionalInterface
public interface EventFilter extends Predicate<Event> {

    static EventFilter all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter and(EventFilter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter or(EventFilter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter not(EventFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter repositoryId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter createdAfter(Instant i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter createdBefore(Instant i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter initiatedBy(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter hasProperty(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventFilter hasProperty(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
