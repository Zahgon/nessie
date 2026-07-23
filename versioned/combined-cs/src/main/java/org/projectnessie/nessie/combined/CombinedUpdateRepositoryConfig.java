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

import org.projectnessie.api.v2.ConfigApi;
import org.projectnessie.client.api.UpdateRepositoryConfigBuilder;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.model.ImmutableUpdateRepositoryConfigRequest;
import org.projectnessie.model.RepositoryConfig;
import org.projectnessie.model.UpdateRepositoryConfigRequest;
import org.projectnessie.model.UpdateRepositoryConfigResponse;

final class CombinedUpdateRepositoryConfig implements UpdateRepositoryConfigBuilder {

    private final ConfigApi configApi;

    private RepositoryConfig update;

    CombinedUpdateRepositoryConfig(ConfigApi configApi) {
        this.configApi = configApi;
    }

    @Override
    public UpdateRepositoryConfigBuilder repositoryConfig(RepositoryConfig update) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRepositoryConfigResponse update() throws NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
