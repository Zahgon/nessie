/*
 * Copyright (C) 2020 Dremio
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
package org.projectnessie.services.impl;

import jakarta.annotation.Nonnull;
import java.util.Objects;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Detached;
import org.projectnessie.model.Reference;
import org.projectnessie.model.Reference.ReferenceType;
import org.projectnessie.model.Tag;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.DetachedRef;
import org.projectnessie.versioned.Hash;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.TagName;
import org.projectnessie.versioned.WithHash;

public final class RefUtil {

    private RefUtil() {
    }

    public static NamedRef toNamedRef(@Nonnull Reference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NamedRef toNamedRef(@Nonnull ReferenceType referenceType, @Nonnull String referenceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reference toReference(@Nonnull NamedRef namedRef, Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reference toReference(@Nonnull NamedRef namedRef, String hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reference toReference(@Nonnull WithHash<NamedRef> hashWitRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceType referenceType(@Nonnull NamedRef namedRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
