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

import org.projectnessie.api.v1.params.ImmutableNamespaceUpdate;
import org.projectnessie.api.v1.params.NamespaceParams;
import org.projectnessie.api.v1.params.NamespaceParamsBuilder;
import org.projectnessie.client.api.UpdateNamespaceResult;
import org.projectnessie.client.builder.BaseUpdateNamespaceBuilder;
import org.projectnessie.error.NessieNamespaceNotFoundException;
import org.projectnessie.error.NessieReferenceNotFoundException;
import org.projectnessie.model.CommitMeta;

final class HttpUpdateNamespace extends BaseUpdateNamespaceBuilder {

    private final NessieApiClient client;

    HttpUpdateNamespace(NessieApiClient client) {
        this.client = client;
    }

    @Override
    public void update() throws NessieNamespaceNotFoundException, NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateNamespaceResult updateWithResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpUpdateNamespace commitMeta(CommitMeta commitMeta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
