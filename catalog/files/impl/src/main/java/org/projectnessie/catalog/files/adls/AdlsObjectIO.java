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
package org.projectnessie.catalog.files.adls;

import static com.google.common.base.Preconditions.checkState;
import com.azure.storage.blob.models.BlobStorageException;
import com.azure.storage.blob.models.ParallelTransferOptions;
import com.azure.storage.file.datalake.DataLakeFileClient;
import com.azure.storage.file.datalake.DataLakeFileSystemClient;
import com.azure.storage.file.datalake.options.DataLakeFileInputStreamOptions;
import com.azure.storage.file.datalake.options.DataLakeFileOutputStreamOptions;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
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
import org.projectnessie.catalog.files.config.AdlsNamedFileSystemOptions;
import org.projectnessie.catalog.files.config.AdlsOptions;
import org.projectnessie.storage.uri.StorageUri;

public class AdlsObjectIO implements ObjectIO {

    static final String ADLS_SAS_TOKEN_PREFIX = "adls.sas-token.";

    static final String ADLS_SAS_TOKEN_EXPIRES_AT_MS_PREFIX = "adls.sas-token-expires-at-ms.";

    static final String ADLS_CONNECTION_STRING_PREFIX = "adls.connection-string.";

    static final String ADLS_READ_BLOCK_SIZE_BYTES = "adls.read.block-size-bytes";

    static final String ADLS_WRITE_BLOCK_SIZE_BYTES = "adls.write.block-size-bytes";

    private final AdlsClientSupplier clientSupplier;

    public AdlsObjectIO(AdlsClientSupplier clientSupplier) {
        this.clientSupplier = clientSupplier;
    }

    @Override
    public void ping(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream readObject(StorageUri uri) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputStream writeObject(StorageUri uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjects(List<StorageUri> uris) throws IOException {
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

    @Override
    public void trinoSampleConfig(StorageUri warehouse, Map<String, String> icebergConfig, BiConsumer<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, String> icebergConfigOverrides(StorageLocations storageLocations, BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void putConfigAndCredential(String key, String value, BiConsumer<String, String> config, Map<String, String> credentialConfig) {
        config.accept(key, value);
        credentialConfig.put(key, value);
    }

    private static Set<String> credentialPrefixes(StorageLocations storageLocations) {
        return Stream.concat(Stream.of(storageLocations.warehouseLocation()), Stream.concat(storageLocations.writeableLocations().stream(), storageLocations.readonlyLocations().stream())).filter(uri -> AdlsLocation.isAdlsScheme(uri.scheme())).map(StorageUri::toString).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    void icebergConfigDefaults(BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
