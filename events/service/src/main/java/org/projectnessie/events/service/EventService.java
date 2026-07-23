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

import jakarta.annotation.Nullable;
import java.security.Principal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.projectnessie.events.api.ContentStoredEvent;
import org.projectnessie.events.api.Event;
import org.projectnessie.events.api.EventType;
import org.projectnessie.events.api.ReferenceCreatedEvent;
import org.projectnessie.events.spi.EventSubscriber;
import org.projectnessie.events.spi.EventSubscription;
import org.projectnessie.events.spi.ImmutableEventSubscription;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.Operation;
import org.projectnessie.model.Operation.Delete;
import org.projectnessie.model.Operation.Put;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Commit;
import org.projectnessie.versioned.CommitResult;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.MergeResult;
import org.projectnessie.versioned.ReferenceAssignedResult;
import org.projectnessie.versioned.ReferenceCreatedResult;
import org.projectnessie.versioned.ReferenceDeletedResult;
import org.projectnessie.versioned.Result;
import org.projectnessie.versioned.TransplantResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

/**
 * Base class for event services.
 *
 * <p>This class takes care of starting and stopping the subscribers, and provides helper methods
 * for handling incoming results from the version store, and for firing events.
 *
 * <p>This class is meant to be used as a singleton. It provides all the required functionality to
 * process and deliver events. Subclasses may override some of the protected methods to add support
 * for tracing, or to implement more sophisticated delivery logic.
 */
public class EventService implements AutoCloseable {

    public static final String SUBSCRIPTION_ID_MDC_KEY = "nessie.events.subscription.id";

    public static final String EVENT_ID_MDC_KEY = "nessie.events.event.id";

    private static final Logger LOGGER = LoggerFactory.getLogger(EventService.class);

    protected final EventConfig config;

    protected final EventFactory factory;

    protected final EventSubscribers subscribers;

    private volatile boolean started;

    private boolean hasContentSubscribers;

    private boolean hasCommitSubscribers;

    public EventService(EventConfig config, EventFactory factory, EventSubscribers subscribers) {
        this.config = config;
        this.factory = factory;
        this.subscribers = subscribers;
    }

    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onVersionStoreEvent(VersionStoreEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void onCommitResult(CommitResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received commit result: {}", result);
        fireCommitEvent(result.getCommit(), result.getTargetBranch(), repositoryId, user);
    }

    private void onMergeResult(MergeResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received merge result: {}", result);
        fireMergeEvent(result, repositoryId, user);
    }

    private void onTransplantResult(TransplantResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received transplant result: {}", result);
        fireTransplantEvent(result, repositoryId, user);
    }

    private void onReferenceCreatedResult(ReferenceCreatedResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received branch created result: {}", result);
        fireEvent(factory.newReferenceCreatedEvent(result, repositoryId, user));
    }

    private void onReferenceAssignedResult(ReferenceAssignedResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received reference assigned result: {}", result);
        fireEvent(factory.newReferenceUpdatedEvent(result, repositoryId, user));
    }

    private void onReferenceDeletedResult(ReferenceDeletedResult result, String repositoryId, @Nullable Principal user) {
        LOGGER.debug("Received reference deleted result: {}", result);
        fireEvent(factory.newReferenceDeletedEvent(result, repositoryId, user));
    }

    private void fireCommitEvent(Commit commit, BranchName targetBranch, String repositoryId, @Nullable Principal user) {
        fireEvent(factory.newCommitEvent(commit, targetBranch, repositoryId, user));
        if (hasContentSubscribers) {
            fireContentEvents(commit, targetBranch, repositoryId, user);
        }
    }

    private void fireMergeEvent(MergeResult result, String repositoryId, @Nullable Principal user) {
        fireEvent(factory.newMergeEvent(result, repositoryId, user));
        if (hasCommitSubscribers) {
            for (Commit commit : result.getCreatedCommits()) {
                fireCommitEvent(commit, result.getTargetBranch(), repositoryId, user);
            }
        }
    }

    private void fireTransplantEvent(TransplantResult result, String repositoryId, @Nullable Principal user) {
        fireEvent(factory.newTransplantEvent(result, repositoryId, user));
        if (hasCommitSubscribers) {
            for (Commit commit : result.getCreatedCommits()) {
                fireCommitEvent(commit, result.getTargetBranch(), repositoryId, user);
            }
        }
    }

    private void fireContentEvents(Commit commit, BranchName targetBranch, String repositoryId, @Nullable Principal user) {
        List<Operation> operations = commit.getOperations();
        if (operations != null && !operations.isEmpty()) {
            Hash hash = Objects.requireNonNull(commit.getHash());
            Instant commitTime = Objects.requireNonNull(commit.getCommitMeta().getCommitTime());
            for (Operation operation : operations) {
                ContentKey contentKey = operation.getKey();
                if (operation instanceof Put put) {
                    Content content = put.getContent();
                    fireEvent(factory.newContentStoredEvent(targetBranch, hash, commitTime, contentKey, content, repositoryId, user));
                } else if (operation instanceof Delete) {
                    fireEvent(factory.newContentRemovedEvent(targetBranch, hash, commitTime, contentKey, repositoryId, user));
                }
            }
        }
    }

    protected void fireEvent(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deliverEvent(Event event, EventSubscriber subscriber, EventSubscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
