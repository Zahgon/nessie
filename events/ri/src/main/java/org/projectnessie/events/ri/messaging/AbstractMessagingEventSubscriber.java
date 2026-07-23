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
package org.projectnessie.events.ri.messaging;

import static org.projectnessie.events.ri.messaging.MessageHeaders.API_VERSION;
import static org.projectnessie.events.ri.messaging.MessageHeaders.COMMIT_CREATION_TIME;
import static org.projectnessie.events.ri.messaging.MessageHeaders.EVENT_CREATION_TIME;
import static org.projectnessie.events.ri.messaging.MessageHeaders.EVENT_ID;
import static org.projectnessie.events.ri.messaging.MessageHeaders.EVENT_TYPE;
import static org.projectnessie.events.ri.messaging.MessageHeaders.INITIATOR;
import static org.projectnessie.events.ri.messaging.MessageHeaders.REPOSITORY_ID;
import static org.projectnessie.events.ri.messaging.MessageHeaders.SPEC_VERSION;
import java.time.Instant;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.function.BiConsumer;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.eclipse.microprofile.reactive.messaging.Metadata;
import org.projectnessie.events.api.CommitEvent;
import org.projectnessie.events.api.ContentEvent;
import org.projectnessie.events.api.Event;
import org.projectnessie.events.api.EventType;
import org.projectnessie.events.ri.messaging.config.MessagingEventSubscribersConfig.EventSubscriberConfig;
import org.projectnessie.events.spi.EventFilter;
import org.projectnessie.events.spi.EventSubscriber;
import org.projectnessie.events.spi.EventSubscription;
import org.projectnessie.events.spi.EventTypeFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * An {@link EventSubscriber} that publishes events to any compatible messaging system.
 *
 * @param <T> The record value type emitted by this subscriber.
 */
public abstract class AbstractMessagingEventSubscriber<T> implements EventSubscriber {

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractMessagingEventSubscriber.class);

    private final Emitter<T> emitter;

    private final EventSubscriberConfig config;

    private String serverSpecVersion;

    private String apiVersion;

    private EventFilter eventFilter;

    private EventTypeFilter eventTypeFilter;

    public AbstractMessagingEventSubscriber(Emitter<T> emitter, EventSubscriberConfig config) {
        this.emitter = emitter;
        this.config = config;
    }

    @Override
    public boolean isBlocking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSubscribe(EventSubscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final EventFilter getEventFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final EventTypeFilter getEventTypeFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireEvent(Event upstreamEvent, T downstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a message to be sent to the messaging system.
     *
     * @param upstreamEvent The event received from Nessie.
     * @param messagePayload The message payload to send to the messaging system.
     * @return The message to be sent to the messaging system.
     */
    protected abstract Message<T> createMessage(Event upstreamEvent, T messagePayload);

    protected void createHeaders(Event event, BiConsumer<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called when the message has been successfully written to the messaging system.
     *
     * @param metadata The metadata of the message that was written.
     * @return A completion stage that completes when the ack has been processed.
     */
    protected abstract CompletionStage<Void> onWriteAck(Metadata metadata);

    /**
     * Called when the message could not be written to the messaging system.
     *
     * @param error The error that occurred.
     * @param metadata The metadata of the message that was not written.
     * @return A completion stage that completes when the nack has been processed.
     */
    protected abstract CompletionStage<Void> onWriteNack(Throwable error, Metadata metadata);
}
