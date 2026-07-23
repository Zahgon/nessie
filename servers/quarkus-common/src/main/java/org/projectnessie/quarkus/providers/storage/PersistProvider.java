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
package org.projectnessie.quarkus.providers.storage;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.String.format;
import static org.projectnessie.quarkus.config.QuarkusStoreConfig.DEFAULT_CONFIG_CACHE_ENABLE_SOFT_REFERENCES;
import static org.projectnessie.quarkus.config.QuarkusStoreConfig.DEFAULT_CONFIG_CAPACITY_OVERSHOOT;
import static org.projectnessie.versioned.storage.common.logic.Logics.repositoryLogic;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.runtime.StartupEvent;
import io.smallrye.common.os.OS;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Default;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import java.time.Duration;
import java.util.Optional;
import java.util.UUID;
import org.projectnessie.quarkus.config.QuarkusStoreConfig;
import org.projectnessie.quarkus.config.VersionStoreConfig;
import org.projectnessie.quarkus.config.VersionStoreConfig.VersionStoreType;
import org.projectnessie.quarkus.providers.NotObserved;
import org.projectnessie.quarkus.providers.ServerInstanceId;
import org.projectnessie.quarkus.providers.UninitializedRepository;
import org.projectnessie.quarkus.providers.versionstore.StoreType.Literal;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.versioned.storage.cache.CacheBackend;
import org.projectnessie.versioned.storage.cache.CacheConfig;
import org.projectnessie.versioned.storage.cache.CacheSizing;
import org.projectnessie.versioned.storage.cache.DistributedCacheInvalidation;
import org.projectnessie.versioned.storage.cache.DistributedCacheInvalidationConsumer;
import org.projectnessie.versioned.storage.cache.DistributedCacheInvalidations;
import org.projectnessie.versioned.storage.cache.PersistCaches;
import org.projectnessie.versioned.storage.common.persist.Backend;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.PersistFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class PersistProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(PersistProvider.class);

    private final Instance<BackendBuilder> backendBuilder;

    private final Instance<Backend> backend;

    private final VersionStoreConfig versionStoreConfig;

    private final ServerConfig serverConfig;

    private final QuarkusStoreConfig storeConfig;

    @Inject
    public PersistProvider(@Any Instance<BackendBuilder> backendBuilder, @Any Instance<Backend> backend, VersionStoreConfig versionStoreConfig, QuarkusStoreConfig storeConfig, ServerConfig serverConfig) {
        this.backendBuilder = backendBuilder;
        this.backend = backend;
        this.versionStoreConfig = versionStoreConfig;
        this.storeConfig = storeConfig;
        this.serverConfig = serverConfig;
    }

    @Produces
    @Singleton
    public Backend produceBackend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeBackend(@Disposes Backend backend) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @Default
    public Persist produceWithInitializedRepository(@UninitializedRepository Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @ServerInstanceId
    public String ephemeralServerInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void eagerPersistInitialization(@Observes StartupEvent event, @NotObserved Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @SuppressWarnings("Slf4jSignOnlyFormat")
    public CacheBackend produceCacheBackend(@Any Instance<MeterRegistry> meterRegistry, @Any Instance<DistributedCacheInvalidation> invalidationSender, @Any Instance<DistributedCacheInvalidationConsumer> cacheInvalidationReceiver, // Depending on `EnvironmentCheck` lets the environment check happen at startup time.
    // Need to do it this way, otherwise we cannot guarantee that the OS check is performed
    // before AddressResolver "runs into trouble" (not finding `/etc/resolv.conf`).
    @SuppressWarnings("unused") EnvironmentCheck environmentCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class EnvironmentCheck {

        public EnvironmentCheck() {
        }
    }

    @Produces
    @Singleton
    public EnvironmentCheck environmentCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @NotObserved
    public Persist producePersist(CacheBackend cacheBackend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
