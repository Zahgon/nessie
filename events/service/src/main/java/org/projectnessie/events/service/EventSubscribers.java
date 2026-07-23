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
package org.projectnessie.events.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.events.api.EventType;
import org.projectnessie.events.spi.EventSubscriber;
import org.projectnessie.events.spi.EventSubscription;
import org.projectnessie.versioned.ResultType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Loads and holds all {@link EventSubscriber}s.
 *
 * <p>The main purpose of this class is to provide a single point of access to all subscribers, and
 * also to provide a bit-mask of all event types that subscribers are subscribed to, for a fast and
 * efficient type-based event filtering.
 *
 * <p>This class is meant to be used as a singleton, or in CDI Dependent pseudo-scope.
 */
public class EventSubscribers implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger(EventSubscribers.class);

    // Visible for testing
    final List<EventSubscriber> subscribers;

    private final EnumSet<EventType> acceptedEventTypes;

    private final EnumSet<ResultType> acceptedResultTypes;

    // guarded by this
    private boolean started;

    // guarded by this
    private boolean closed;

    private Map<EventSubscription, EventSubscriber> subscriptions;

    public EventSubscribers(EventSubscriber... subscribers) {
        this(Arrays.asList(subscribers));
    }

    public EventSubscribers(Collection<EventSubscriber> subscribers) {
        this.subscribers = List.copyOf(subscribers);
        acceptedEventTypes = Arrays.stream(EventType.values()).filter(t -> this.subscribers.stream().anyMatch(s -> s.accepts(t))).collect(Collectors.toCollection(() -> EnumSet.noneOf(EventType.class)));
        acceptedResultTypes = acceptedEventTypes.stream().flatMap(EventSubscribers::map).collect(Collectors.toCollection(() -> EnumSet.noneOf(ResultType.class)));
    }

    public synchronized void start(Function<EventSubscriber, EventSubscription> subscriptionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EventSubscriber> getSubscribers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<EventSubscription, EventSubscriber> getSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSubscribersFor(EventType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSubscribersFor(ResultType resultType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maps a {@link ResultType} to all {@link EventType}s that could be emitted for a result of that
     * type.
     */
    private static Stream<ResultType> map(EventType resultType) {
        return switch(resultType) {
            case COMMIT, CONTENT_STORED, CONTENT_REMOVED ->
                Stream.of(ResultType.COMMIT, ResultType.MERGE, ResultType.TRANSPLANT);
            case MERGE ->
                Stream.of(ResultType.MERGE);
            case TRANSPLANT ->
                Stream.of(ResultType.TRANSPLANT);
            case REFERENCE_CREATED ->
                Stream.of(ResultType.REFERENCE_CREATED);
            case REFERENCE_UPDATED ->
                Stream.of(ResultType.REFERENCE_ASSIGNED);
            case REFERENCE_DELETED ->
                Stream.of(ResultType.REFERENCE_DELETED);
            default ->
                throw new IllegalArgumentException("Unknown result type: " + resultType);
        };
    }
}
