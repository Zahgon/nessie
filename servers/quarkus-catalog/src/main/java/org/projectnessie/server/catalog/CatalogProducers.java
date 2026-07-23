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
package org.projectnessie.server.catalog;

import static java.time.Clock.systemUTC;
import com.azure.core.http.HttpClient;
import com.google.auth.http.HttpTransportFactory;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.runtime.StartupEvent;
import io.quarkus.runtime.configuration.ConfigurationException;
import io.smallrye.context.SmallRyeManagedExecutor;
import io.smallrye.context.SmallRyeThreadContext;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;
import jakarta.inject.Singleton;
import java.time.Clock;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.microprofile.context.ThreadContext;
import org.projectnessie.catalog.files.ResolvingObjectIO;
import org.projectnessie.catalog.files.adls.AdlsClientSupplier;
import org.projectnessie.catalog.files.adls.AdlsClients;
import org.projectnessie.catalog.files.adls.AdlsExceptionMapper;
import org.projectnessie.catalog.files.api.BackendExceptionMapper;
import org.projectnessie.catalog.files.api.ObjectIO;
import org.projectnessie.catalog.files.api.RequestSigner;
import org.projectnessie.catalog.files.config.AdlsConfig;
import org.projectnessie.catalog.files.config.GcsConfig;
import org.projectnessie.catalog.files.config.S3Config;
import org.projectnessie.catalog.files.config.S3StsCache;
import org.projectnessie.catalog.files.gcs.GcsClients;
import org.projectnessie.catalog.files.gcs.GcsExceptionMapper;
import org.projectnessie.catalog.files.gcs.GcsStorageSupplier;
import org.projectnessie.catalog.files.s3.S3ClientSupplier;
import org.projectnessie.catalog.files.s3.S3Clients;
import org.projectnessie.catalog.files.s3.S3CredentialsResolver;
import org.projectnessie.catalog.files.s3.S3ExceptionMapper;
import org.projectnessie.catalog.files.s3.S3Sessions;
import org.projectnessie.catalog.files.s3.S3Signer;
import org.projectnessie.catalog.files.s3.StsClientsPool;
import org.projectnessie.catalog.files.s3.StsCredentialsManager;
import org.projectnessie.catalog.secrets.SecretsProvider;
import org.projectnessie.catalog.service.config.LakehouseConfig;
import org.projectnessie.catalog.service.config.SecretsValidation;
import org.projectnessie.catalog.service.config.SmallryeConfigs;
import org.projectnessie.catalog.service.impl.IcebergExceptionMapper;
import org.projectnessie.catalog.service.impl.IllegalArgumentExceptionMapper;
import org.projectnessie.catalog.service.impl.NessieExceptionMapper;
import org.projectnessie.catalog.service.impl.PreviousTaskExceptionMapper;
import org.projectnessie.nessie.tasks.async.TasksAsync;
import org.projectnessie.nessie.tasks.async.pool.JavaPoolTasksAsync;
import org.projectnessie.nessie.tasks.async.wrapping.ThreadContextTasksAsync;
import org.projectnessie.nessie.tasks.service.TasksServiceConfig;
import org.projectnessie.nessie.tasks.service.impl.TasksServiceExecutor;
import org.projectnessie.quarkus.config.CatalogServiceConfig;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.http.SdkHttpClient;

/**
 * "Quick and dirty" producers providing connection to Nessie, a "storage" impl and object-store
 * I/O.
 */
public class CatalogProducers {

    private static final Logger LOGGER = LoggerFactory.getLogger(CatalogProducers.class);

    void eagerCatalogConfigValidation(@Observes StartupEvent ev, LakehouseConfig lakehouseConfig, SmallryeConfigs smallryeConfigs, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @CatalogS3Client
    public SdkHttpClient sdkHttpClient(S3Config s3config, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeSdkHttpClient(@Disposes @CatalogS3Client SdkHttpClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public StsClientsPool stsClientsPool(S3StsCache s3StsCache, @CatalogS3Client SdkHttpClient sdkClient, @Any Instance<MeterRegistry> meterRegistry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public StsCredentialsManager s3SessionsManager(S3StsCache s3StsCache, StsClientsPool clientsPool, SecretsProvider secretsProvider, @Any Instance<MeterRegistry> meterRegistry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public S3Sessions s3sessions(StoreConfig storeConfig, StsCredentialsManager sessionsManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public S3CredentialsResolver s3CredentialsResolver(S3Sessions sessions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public HttpTransportFactory gcsHttpTransportFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public HttpClient adlsHttpClient(AdlsConfig adlsConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @RequestScoped
    public S3ClientSupplier s3ClientSupplier(LakehouseConfig lakehouseConfig, @CatalogS3Client SdkHttpClient sdkClient, S3Sessions sessions, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @RequestScoped
    public AdlsClientSupplier adlsClientSupplier(AdlsConfig adlsConfig, LakehouseConfig lakehouseConfig, HttpClient adlsHttpClient, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @RequestScoped
    public GcsStorageSupplier gcsStorageSupplier(GcsConfig gcsConfig, LakehouseConfig lakehouseConfig, HttpTransportFactory gcsHttpTransportFactory, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @RequestScoped
    public ObjectIO objectIO(S3ClientSupplier s3ClientSupplier, S3CredentialsResolver s3CredentialsResolver, GcsStorageSupplier gcsStorageSupplier, AdlsClientSupplier adlsClientSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @RequestScoped
    public RequestSigner signer(LakehouseConfig lakehouseConfig, SecretsProvider secretsProvider, S3Sessions s3sessions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    public BackendExceptionMapper backendExceptionMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @TasksServiceExecutor
    public TasksAsync tasksAsync(ThreadContext threadContext, CatalogServiceConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ScheduledThreadPoolExecutor buildScheduledExecutor() {
        ScheduledThreadPoolExecutor executorService = new ScheduledThreadPoolExecutor(1, new ThreadFactory() {

            private final ThreadGroup group = Thread.currentThread().getThreadGroup();

            private final AtomicInteger num = new AtomicInteger();

            @Override
            public Thread newThread(Runnable r) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        executorService.allowCoreThreadTimeOut(true);
        return executorService;
    }

    @Produces
    @Singleton
    public TasksServiceConfig tasksServiceConfig(CatalogServiceConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    @Singleton
    @Named("import-jobs")
    public Executor importJobExecutor(ThreadContext threadContext, CatalogServiceConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
