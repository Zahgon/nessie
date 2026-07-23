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
package org.projectnessie.api.v1.params;

import java.util.Objects;
import java.util.StringJoiner;
import javax.annotation.Nullable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.immutables.builder.Builder;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Validation;

public class MultipleNamespacesParams {

    @Parameter(description = "name of ref to fetch", examples = { @ExampleObject(ref = "ref") })
    @PathParam("ref")
    @jakarta.ws.rs.PathParam("ref")
    @NotNull
    @jakarta.validation.constraints.NotNull
    @Pattern(regexp = Validation.REF_NAME_REGEX, message = Validation.REF_NAME_MESSAGE)
    @jakarta.validation.constraints.Pattern(regexp = Validation.REF_NAME_REGEX, message = Validation.REF_NAME_MESSAGE)
    private String refName;

    @Parameter(description = "the name of the namespace", examples = { @ExampleObject(ref = "namespaceName"), @ExampleObject(ref = "emptyNamespaceName") })
    @QueryParam("name")
    @jakarta.ws.rs.QueryParam("name")
    @Nullable
    @jakarta.annotation.Nullable
    private Namespace namespace;

    @Parameter(description = "a particular hash on the given ref", examples = { @ExampleObject(ref = "nullHash"), @ExampleObject(ref = "hash") })
    @QueryParam("hashOnRef")
    @jakarta.ws.rs.QueryParam("hashOnRef")
    @Nullable
    @jakarta.annotation.Nullable
    private String hashOnRef;

    public MultipleNamespacesParams() {
    }

    @Builder.Constructor
    MultipleNamespacesParams(@NotNull @jakarta.validation.constraints.NotNull String refName, @Nullable @jakarta.annotation.Nullable Namespace namespace, @Nullable @jakarta.annotation.Nullable String hashOnRef) {
        this.refName = refName;
        this.namespace = namespace;
        this.hashOnRef = hashOnRef;
    }

    public String getRefName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    public Namespace getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    public String getHashOnRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultipleNamespacesParamsBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
