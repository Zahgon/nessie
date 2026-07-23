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
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import jakarta.annotation.Nullable;
import org.projectnessie.versioned.BranchName;
import org.projectnessie.versioned.DetachedRef;
import org.projectnessie.versioned.NamedRef;
import org.projectnessie.versioned.TagName;

public final class HashValidator {

    public static final HashValidator DEFAULT = new HashValidator();

    private final String refDescription;

    private final String hashDescription;

    private boolean refMustBeBranch;

    private boolean refMustBeBranchOrTag;

    private boolean hashMustBeUnambiguous;

    public HashValidator() {
        this("Hash");
    }

    public HashValidator(String hashDescription) {
        this("Reference", hashDescription);
    }

    public HashValidator(String refDescription, String hashDescription) {
        this.refDescription = refDescription;
        this.hashDescription = hashDescription;
    }

    @SuppressWarnings("ReferenceEquality")
    public void validate(NamedRef namedRef, @Nullable ParsedHash parsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    public HashValidator refMustBeBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    public HashValidator refMustBeBranchOrTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    public HashValidator hashMustBeUnambiguous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
