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
package org.projectnessie.nessie.combined;

import static org.projectnessie.nessie.combined.EmptyHttpHeaders.emptyHttpHeaders;
import org.projectnessie.client.NessieClientBuilder;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.services.authz.AbstractBatchAccessChecker;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.ApiContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.rest.RestV2ConfigResource;
import org.projectnessie.services.rest.RestV2TreeResource;
import org.projectnessie.versioned.VersionStore;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.versionstore.VersionStoreImpl;

/**
 * Builder for a {@link NessieApiV2} client that directly accesses the {@linkplain
 * #withPersist(Persist) provided <code>Persist</code>} instance.
 */
public class CombinedClientBuilder extends NessieClientBuilder.AbstractNessieClientBuilder {

    private Persist persist;

    private RestV2ConfigResource configResource;

    private RestV2TreeResource treeResource;

    public CombinedClientBuilder() {
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int priority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CombinedClientBuilder withConfigResource(RestV2ConfigResource configResource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CombinedClientBuilder withTreeResource(RestV2TreeResource treeResource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CombinedClientBuilder withPersist(Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public CombinedClientBuilder withApiContext(ApiContext apiContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <API extends NessieApi> API build(Class<API> apiContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
