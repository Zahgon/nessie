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
package org.projectnessie.versioned.storage.bigtable;

import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.NoCredentialsProvider;
import com.google.api.gax.grpc.ChannelPoolSettings;
import com.google.api.gax.grpc.InstantiatingGrpcChannelProvider;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminSettings;
import com.google.cloud.bigtable.data.v2.BigtableDataClient;
import com.google.cloud.bigtable.data.v2.BigtableDataSettings;
import com.google.cloud.bigtable.data.v2.stub.EnhancedBigtableStubSettings;
import jakarta.annotation.Nullable;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public final class BigTableClientsFactory {

    public static BigtableDataClient createDataClient(String projectId, BigTableClientsConfig config, @Nullable CredentialsProvider credentialsProvider) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // OpenCensus is deprecated in BT for removal
    @SuppressWarnings("deprecation")
    private static void enableOpenCensus() {
        BigtableDataSettings.enableOpenCensusStats();
        BigtableDataSettings.enableGfeOpenCensusStats();
    }

    public static void applyCommonDataClientSettings(BigtableDataSettings.Builder settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigtableTableAdminClient createTableAdminClient(String projectId, BigTableClientsConfig config, @Nullable CredentialsProvider credentialsProvider) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void configureDuration(Optional<Duration> config, Consumer<org.threeten.bp.Duration> configurable) {
        config.map(Duration::toMillis).map(org.threeten.bp.Duration::ofMillis).ifPresent(configurable);
    }
}
