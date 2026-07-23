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

import org.projectnessie.events.api.CommitEvent;
import org.projectnessie.events.api.ContentRemovedEvent;
import org.projectnessie.events.api.ContentStoredEvent;
import org.projectnessie.events.api.Event;
import org.projectnessie.events.api.EventType;
import org.projectnessie.events.api.MergeEvent;
import org.projectnessie.events.api.ReferenceCreatedEvent;
import org.projectnessie.events.api.ReferenceDeletedEvent;
import org.projectnessie.events.api.ReferenceUpdatedEvent;
import org.projectnessie.events.api.TransplantEvent;

/**
 * A subscriber for events.
 *
 * <p>This is the main SPI interface that must be implemented in order to receive events from
 * Nessie.
 *
 * <p>How subscribers are registered with Nessie is implementation-specific. For example, if Nessie
 * is running on Quarkus, subscribers are typically discovered by CDI and classpath scanning.
 *
 * <p>Implementations of this interface must not block. If blocking I/O is required, then the {@link
 * #isBlocking()} method should return {@code true}.
 *
 * <p>Please note that this interface may evolve in the future, and more methods may be added. These
 * will always be default methods, so that existing implementations will continue to work. But it is
 * important that SPI implementers be prepared to cope with such evolutions.
 */
public interface EventSubscriber extends AutoCloseable {

    /**
     * Called when the subscriber is registered by Nessie.
     *
     * <p>Any initialization work, such as reading configuration, opening remote connections, etc.,
     * should be done here, and not in the constructor.
     */
    void onSubscribe(EventSubscription subscription);

    default boolean isBlocking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default EventTypeFilter getEventTypeFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default EventFilter getEventFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean accepts(EventType eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean accepts(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onReferenceCreated(ReferenceCreatedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onReferenceUpdated(ReferenceUpdatedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onReferenceDeleted(ReferenceDeletedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onCommit(CommitEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onMerge(MergeEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onTransplant(TransplantEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onContentStored(ContentStoredEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onContentRemoved(ContentRemovedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onEvent(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called when the Nessie server is stopped. Subscribers should release any resources they hold in
     * this method.
     */
    @Override
    void close() throws Exception;
}
