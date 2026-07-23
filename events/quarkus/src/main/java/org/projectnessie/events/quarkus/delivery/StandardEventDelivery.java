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
package org.projectnessie.events.quarkus.delivery;

import io.vertx.core.Vertx;
import java.time.Duration;
import org.projectnessie.events.api.Event;
import org.projectnessie.events.quarkus.config.QuarkusEventConfig;
import org.projectnessie.events.spi.EventSubscriber;

/**
 * A Non-blocking {@link RetriableEventDelivery} that executes delivery attempts directly on Vert.x
 * event loop. Suitable only for subscribers that do not block the event loop.
 */
class StandardEventDelivery extends RetriableEventDelivery {

    private final Event event;

    private final EventSubscriber subscriber;

    private final QuarkusEventConfig.RetryConfig config;

    private final Vertx vertx;

    private RetriableEventDelivery self = this;

    StandardEventDelivery(Event event, EventSubscriber subscriber, QuarkusEventConfig.RetryConfig config, Vertx vertx) {
        this.event = event;
        this.subscriber = subscriber;
        this.config = config;
        this.vertx = vertx;
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void startAttempt(int currentAttempt, Duration nextDelay, Throwable previousError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void tryDeliver(int currentAttempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void attemptFailed(int lastAttempt, Duration nextDelay, Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void scheduleRetry(int lastAttempt, Duration nextDelay, Throwable lastError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    final void setSelf(RetriableEventDelivery self) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    final RetriableEventDelivery getSelf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Throwable addSuppressed(Throwable current, Throwable previous) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
