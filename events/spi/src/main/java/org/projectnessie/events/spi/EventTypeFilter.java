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

import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.function.Predicate;
import org.projectnessie.events.api.EventType;

/**
 * A filter for {@link EventType}s.
 */
public interface EventTypeFilter extends Predicate<EventType> {

    static EventTypeFilter all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventTypeFilter none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventTypeFilter of(EventType eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventTypeFilter of(EventType... eventTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EventTypeFilter of(Collection<EventType> eventTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
