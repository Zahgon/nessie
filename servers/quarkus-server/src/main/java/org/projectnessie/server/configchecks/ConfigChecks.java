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
package org.projectnessie.server.configchecks;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.projectnessie.quarkus.config.QuarkusJdbcConfig;
import org.projectnessie.quarkus.config.QuarkusNessieAuthenticationConfig;
import org.projectnessie.quarkus.config.QuarkusNessieAuthorizationConfig;
import org.projectnessie.quarkus.config.QuarkusServerConfig;
import org.projectnessie.quarkus.config.VersionStoreConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("unused")
public class ConfigChecks {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigChecks.class);

    @Inject
    VersionStoreConfig versionStoreConfig;

    @Inject
    QuarkusNessieAuthenticationConfig authenticationConfig;

    @Inject
    QuarkusNessieAuthorizationConfig authorizationConfig;

    @Inject
    QuarkusServerConfig serverConfig;

    @Inject
    QuarkusJdbcConfig jdbcConfig;

    @SuppressWarnings("deprecation")
    public void configCheck(@Observes StartupEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
