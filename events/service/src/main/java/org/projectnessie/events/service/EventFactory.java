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
import java.util.Objects;
import java.util.Optional;
import org.projectnessie.events.api.Event;
import org.projectnessie.events.api.EventType;
import org.projectnessie.events.api.ImmutableCommitEvent;
import org.projectnessie.events.api.ImmutableContentRemovedEvent;
import org.projectnessie.events.api.ImmutableContentStoredEvent;
import org.projectnessie.events.api.ImmutableMergeEvent;
import org.projectnessie.events.api.ImmutableReferenceCreatedEvent;
import org.projectnessie.events.api.ImmutableReferenceDeletedEvent;
import org.projectnessie.events.api.ImmutableReferenceUpdatedEvent;
import org.projectnessie.events.api.ImmutableTransplantEvent;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ImmutableCommitMeta;
import org.projectnessie.model.Reference;
import org.projectnessie.model.Tag;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.Commit;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.MergeResult;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.ReferenceAssignedResult;
import org.projectnessie.versioned.ReferenceCreatedResult;
import org.projectnessie.versioned.ReferenceDeletedResult;
import org.projectnessie.versioned.TagName;
import org.projectnessie.versioned.TransplantResult;

/**
 * Factory for creating {@link Event}s from various version store objects, with all the boilerplate
 * code that it requires.
 *
 * <p>This class is meant to be used as a singleton, or in CDI Dependent pseudo-scope.
 */
public class EventFactory {

    protected final EventConfig config;

    public EventFactory(EventConfig config) {
        this.config = config;
    }

    protected Event newCommitEvent(Commit commit, BranchName targetBranch, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newMergeEvent(MergeResult result, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newTransplantEvent(TransplantResult result, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newReferenceCreatedEvent(ReferenceCreatedResult result, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newReferenceUpdatedEvent(ReferenceAssignedResult result, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newReferenceDeletedEvent(ReferenceDeletedResult result, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newContentStoredEvent(BranchName branch, Hash hash, Instant commitTimestamp, ContentKey contentKey, Content content, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Event newContentRemovedEvent(BranchName branch, Hash hash, Instant commitTimestamp, ContentKey contentKey, String repositoryId, @Nullable Principal user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Reference makeReference(NamedRef refName, Hash hash) {
        if (refName instanceof TagName) {
            return Tag.of(refName.getName(), hash.asString());
        } else if (refName instanceof BranchName) {
            return Branch.of(refName.getName(), hash.asString());
        } else {
            throw new UnsupportedOperationException("unsupported reference type, only branches and tags are supported");
        }
    }

    private static Optional<String> extractName(@Nullable Principal user) {
        return user == null || user.getName() == null || user.getName().isEmpty() ? Optional.empty() : Optional.of(user.getName());
    }
}
