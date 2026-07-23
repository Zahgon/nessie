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
package org.projectnessie.services.hash;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;
import jakarta.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.versioned.DetachedRef;
import org.projectnessie.versioned.GetNamedRefsParams;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.ReferenceInfo;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.RelativeCommitSpec;
import org.projectnessie.versioned.VersionStore;

public final class HashResolver {

    private final ServerConfig config;

    private final VersionStore store;

    public HashResolver(ServerConfig config, VersionStore store) {
        this.config = config;
        this.store = store;
    }

    public ResolvedHash resolveToHead(@Nullable String namedRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedHash resolveHashOnRef(@Nullable String namedRef, @Nullable String hashOnRef) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedHash resolveHashOnRef(@Nullable String namedRef, @Nullable String hashOnRef, HashValidator validator) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedHash resolveHashOnRef(ResolvedHash head, @Nullable String hashOnRef, HashValidator validator) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedHash resolveHashOnRef(NamedRef ref, @Nullable Hash currentHead, @Nullable String hashOnRef, HashValidator validator) throws ReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
