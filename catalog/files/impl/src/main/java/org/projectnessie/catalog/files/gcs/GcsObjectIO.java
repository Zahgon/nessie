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
package org.projectnessie.catalog.files.gcs;

import static com.google.common.base.Preconditions.checkState;
import com.google.cloud.ReadChannel;
import com.google.cloud.WriteChannel;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.Storage.BlobSourceOption;
import com.google.cloud.storage.Storage.BlobWriteOption;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.catalog.files.api.ObjectIO;
import org.projectnessie.catalog.files.api.StorageLocations;
import org.projectnessie.catalog.files.config.GcsBucketOptions;
import org.projectnessie.catalog.secrets.KeySecret;
import org.projectnessie.catalog.secrets.SecretType;
import org.projectnessie.storage.uri.StorageUri;

public class GcsObjectIO implements ObjectIO {

    static final String GCS_PROJECT_ID = "gcs.project-id";

    static final String GCS_CLIENT_LIB_TOKEN = "gcs.client-lib-token";

    static final String GCS_SERVICE_HOST = "gcs.service.host";

    static final String GCS_DECRYPTION_KEY = "gcs.decryption-key";

    static final String GCS_ENCRYPTION_KEY = "gcs.encryption-key";

    static final String GCS_USER_PROJECT = "gcs.user-project";

    static final String GCS_READ_CHUNK_SIZE = "gcs.channel.read.chunk-size-bytes";

    static final String GCS_WRITE_CHUNK_SIZE = "gcs.channel.write.chunk-size-bytes";

    static final String GCS_DELETE_BATCH_SIZE = "gcs.delete.batch-size";

    static final String GCS_OAUTH2_TOKEN = "gcs.oauth2.token";

    static final String GCS_OAUTH2_TOKEN_EXPIRES_AT = "gcs.oauth2.token-expires-at";

    static final String GCS_NO_AUTH = "gcs.no-auth";

    private final GcsStorageSupplier storageSupplier;

    public GcsObjectIO(GcsStorageSupplier storageSupplier) {
        this.storageSupplier = storageSupplier;
    }

    @Override
    public void ping(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream readObject(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputStream writeObject(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjects(List<StorageUri> uris) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> canResolve(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureIcebergWarehouse(StorageUri warehouse, BiConsumer<String, String> defaultConfig, BiConsumer<String, String> configOverride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureIcebergTable(StorageLocations storageLocations, BiConsumer<String, String> config, BiConsumer<String, Map<String, String>> storageCredential, Predicate<Duration> enableRequestSigning, boolean canDoCredentialsVending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Set<String> credentialPrefixes(StorageLocations storageLocations) {
        return Stream.concat(Stream.of(storageLocations.warehouseLocation()), Stream.concat(storageLocations.writeableLocations().stream(), storageLocations.readonlyLocations().stream())).filter(uri -> GcsLocation.isGcsScheme(uri.scheme())).map(StorageUri::toString).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Override
    public void trinoSampleConfig(StorageUri warehouse, Map<String, String> icebergConfig, BiConsumer<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    GcsBucketOptions icebergConfigOverrides(StorageLocations storageLocations, BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void icebergConfigDefaults(BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
