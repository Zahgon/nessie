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
package org.projectnessie.services.authz;

import jakarta.annotation.Nullable;
import java.util.Set;
import org.immutables.value.Value;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.IdentifiedContentKey;
import org.projectnessie.model.RepositoryConfig;
import org.projectnessie.versioned.NamedRef;

/**
 * Describes a check operation.
 */
@Value.Immutable
public interface Check {

    @Value.Parameter(order = 1)
    CheckType type();

    @Nullable
    @Value.Parameter(order = 2)
    NamedRef ref();

    @Nullable
    @Value.Parameter(order = 3)
    ContentKey key();

    @Nullable
    @Value.Parameter(order = 4)
    String contentId();

    @Nullable
    @Value.Parameter(order = 5)
    Content.Type contentType();

    @Nullable
    @Value.Parameter(order = 6)
    IdentifiedContentKey identifiedKey();

    @Nullable
    @Value.Parameter(order = 7)
    RepositoryConfig.Type repositoryConfigType();

    @Value.Parameter(order = 8)
    Set<String> actions();

    static Check check(CheckType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, RepositoryConfig.Type repositoryConfigType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, NamedRef ref, ContentKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, NamedRef ref, ContentKey key, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check check(CheckType type, NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ImmutableCheck.Builder builder(CheckType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum CheckType {

        /**
         * See {@link BatchAccessChecker#canViewReference(NamedRef)}.
         */
        VIEW_REFERENCE(true, false, false),
        /**
         * See {@link BatchAccessChecker#canCreateReference(NamedRef)}.
         */
        CREATE_REFERENCE(true, false, false),
        /**
         * See {@link BatchAccessChecker#canAssignRefToHash(NamedRef)}.
         */
        ASSIGN_REFERENCE_TO_HASH(true, false, false),
        /**
         * See {@link BatchAccessChecker#canDeleteReference(NamedRef)}.
         */
        DELETE_REFERENCE(true, false, false),
        /**
         * See {@link BatchAccessChecker#canReadEntries(NamedRef)}.
         */
        READ_ENTRIES(true, false, false),
        /**
         * See {@link BatchAccessChecker#canReadContentKey(NamedRef, IdentifiedContentKey)}.
         */
        READ_CONTENT_KEY(true, true, false),
        /**
         * See {@link BatchAccessChecker#canListCommitLog(NamedRef)}.
         */
        LIST_COMMIT_LOG(true, false, false),
        /**
         * See {@link BatchAccessChecker#canCommitChangeAgainstReference(NamedRef)}.
         */
        COMMIT_CHANGE_AGAINST_REFERENCE(true, false, false),
        /**
         * See {@link BatchAccessChecker#canReadEntityValue(NamedRef, IdentifiedContentKey)}.
         */
        READ_ENTITY_VALUE(true, true, false),
        /**
         * See {@link BatchAccessChecker#canCreateEntity(NamedRef, IdentifiedContentKey)}.
         */
        CREATE_ENTITY(true, true, false),
        /**
         * See {@link BatchAccessChecker#canUpdateEntity(NamedRef, IdentifiedContentKey)}.
         */
        UPDATE_ENTITY(true, true, false),
        /**
         * See {@link BatchAccessChecker#canDeleteEntity(NamedRef, IdentifiedContentKey)}.
         */
        DELETE_ENTITY(true, true, false),
        READ_REPOSITORY_CONFIG(false, false, true),
        UPDATE_REPOSITORY_CONFIG(false, false, true);

        private final boolean ref;

        private final boolean content;

        private final boolean repositoryConfigType;

        CheckType(boolean ref, boolean content, boolean repositoryConfigType) {
            this.ref = ref;
            this.content = content;
            this.repositoryConfigType = repositoryConfigType;
        }

        public boolean isRef() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isRepositoryConfigType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static Check canViewReference(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canCreateReference(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canAssignRefToHash(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canDeleteReference(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadEntries(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadContentKey(NamedRef ref, ContentKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadContentKey(NamedRef ref, ContentKey key, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadContentKey(NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadContentKey(NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canListCommitLog(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canCommitChangeAgainstReference(NamedRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadEntityValue(NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadEntityValue(NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canCreateEntity(NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canCreateEntity(NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canUpdateEntity(NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canUpdateEntity(NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canDeleteEntity(NamedRef ref, IdentifiedContentKey identifiedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canDeleteEntity(NamedRef ref, IdentifiedContentKey identifiedKey, Set<String> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canReadRepositoryConfig(RepositoryConfig.Type repositoryConfigType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Check canUpdateRepositoryConfig(RepositoryConfig.Type repositoryConfigType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
