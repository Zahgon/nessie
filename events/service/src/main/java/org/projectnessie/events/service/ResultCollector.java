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

import java.security.Principal;
import java.util.function.Consumer;
import org.projectnessie.versioned.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A collector for {@link Result}s produced by the version store.
 *
 * <p>Instances of this class are meant to be injected into version stores to collect results.
 *
 * <p>The main reason why this functionality is not part of the {@link EventService} is that {@link
 * EventService} is meant to be a singleton, while {@link ResultCollector} is meant to be
 * instantiated per request, in order to capture the user principal that initiated the request, and
 * the target repository id.
 */
public class ResultCollector implements Consumer<Result> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ResultCollector.class);

    protected final EventSubscribers subscribers;

    protected final String repositoryId;

    protected final Principal user;

    protected final Consumer<VersionStoreEvent> destination;

    /**
     * Creates a new instance that forwards received {@link Result}s to the given {@link EventService}
     * synchronously.
     */
    public ResultCollector(EventSubscribers subscribers, String repositoryId, Principal user, EventService destination) {
        this(subscribers, repositoryId, user, destination::onVersionStoreEvent);
    }

    /**
     * Creates a new instance that forwards received {@link Result}s to the given {@link Consumer},
     * allowing implementers to control how the event is delivered to the {@link EventService}.
     */
    public ResultCollector(EventSubscribers subscribers, String repositoryId, Principal user, Consumer<VersionStoreEvent> destination) {
        this.subscribers = subscribers;
        this.repositoryId = repositoryId;
        this.user = user;
        this.destination = destination;
    }

    @Override
    public void accept(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean shouldProcess(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void forwardToEventService(VersionStoreEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
