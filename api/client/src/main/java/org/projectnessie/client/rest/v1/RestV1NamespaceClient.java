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
package org.projectnessie.client.rest.v1;

import javax.validation.constraints.NotNull;
import org.projectnessie.api.v1.http.HttpNamespaceApi;
import org.projectnessie.api.v1.params.MultipleNamespacesParams;
import org.projectnessie.api.v1.params.NamespaceParams;
import org.projectnessie.api.v1.params.NamespaceUpdate;
import org.projectnessie.client.http.HttpClient;
import org.projectnessie.error.NessieNamespaceAlreadyExistsException;
import org.projectnessie.error.NessieNamespaceNotEmptyException;
import org.projectnessie.error.NessieNamespaceNotFoundException;
import org.projectnessie.error.NessieReferenceNotFoundException;
import org.projectnessie.model.GetNamespacesResponse;
import org.projectnessie.model.Namespace;

class RestV1NamespaceClient implements HttpNamespaceApi {

    private final HttpClient client;

    RestV1NamespaceClient(HttpClient client) {
        this.client = client;
    }

    @Override
    public Namespace createNamespace(@NotNull @jakarta.validation.constraints.NotNull NamespaceParams params, @NotNull @jakarta.validation.constraints.NotNull Namespace namespace) throws NessieNamespaceAlreadyExistsException, NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteNamespace(@NotNull @jakarta.validation.constraints.NotNull NamespaceParams params) throws NessieNamespaceNotFoundException, NessieNamespaceNotEmptyException, NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Namespace getNamespace(@NotNull @jakarta.validation.constraints.NotNull NamespaceParams params) throws NessieNamespaceNotFoundException, NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetNamespacesResponse getNamespaces(@NotNull @jakarta.validation.constraints.NotNull MultipleNamespacesParams params) throws NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateProperties(@NotNull @jakarta.validation.constraints.NotNull NamespaceParams params, @NotNull @jakarta.validation.constraints.NotNull NamespaceUpdate namespaceUpdate) throws NessieNamespaceNotFoundException, NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
