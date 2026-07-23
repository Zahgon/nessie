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
package org.projectnessie.versioned.storage.cache;

import jakarta.annotation.Nonnull;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;

final class DistributedInvalidationsCacheBackend implements CacheBackend {

    private final CacheBackend local;

    private final DistributedCacheInvalidation sender;

    DistributedInvalidationsCacheBackend(DistributedCacheInvalidations distributedCacheInvalidations) {
        this.local = distributedCacheInvalidations.localBackend();
        this.sender = distributedCacheInvalidations.invalidationSender();
        distributedCacheInvalidations.invalidationListenerReceiver().applyDistributedCacheInvalidation(new DistributedCacheInvalidation() {

            @Override
            public void evictObj(String repositoryId, ObjId objId) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void evictReference(String repositoryId, String refName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    @Override
    public Persist wrap(@Nonnull Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Obj get(@Nonnull String repositoryId, @Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(@Nonnull String repositoryId, @Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putLocal(@Nonnull String repositoryId, @Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putNegative(@Nonnull String repositoryId, @Nonnull ObjId id, @Nonnull ObjType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@Nonnull String repositoryId, @Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear(@Nonnull String repositoryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference getReference(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeReference(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReferenceLocal(@Nonnull String repositoryId, @Nonnull Reference r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReference(@Nonnull String repositoryId, @Nonnull Reference r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReferenceNegative(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
