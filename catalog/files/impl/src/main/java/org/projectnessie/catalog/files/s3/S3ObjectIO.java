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
package org.projectnessie.catalog.files.s3;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.catalog.files.s3.S3Utils.isS3scheme;
import java.io.ByteArrayOutputStream;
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
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.catalog.files.api.ObjectIO;
import org.projectnessie.catalog.files.api.StorageLocations;
import org.projectnessie.catalog.files.config.S3BucketOptions;
import org.projectnessie.catalog.files.config.S3NamedBucketOptions;
import org.projectnessie.storage.uri.StorageUri;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.Delete;
import software.amazon.awssdk.services.s3.model.DeleteObjectsRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.ObjectIdentifier;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

public class S3ObjectIO implements ObjectIO {

    static final String S3_CLIENT_REGION = "client.region";

    static final String S3_ACCESS_KEY_ID = "s3.access-key-id";

    static final String S3_SECRET_ACCESS_KEY = "s3.secret-access-key";

    static final String S3_SESSION_TOKEN = "s3.session-token";

    static final String S3_SESSION_TOKEN_EXPIRES_AT_MS = "s3.session-token-expires-at-ms";

    static final String S3_ENDPOINT = "s3.endpoint";

    static final String S3_ACCESS_POINTS_PREFIX = "s3.access-points.";

    static final String S3_PATH_STYLE_ACCESS = "s3.path-style-access";

    static final String S3_USE_ARN_REGION_ENABLED = "s3.use-arn-region-enabled";

    static final String S3_REMOTE_SIGNING_ENABLED = "s3.remote-signing-enabled";

    static final String S3_SIGNER = "s3.signer";

    private final S3ClientSupplier s3clientSupplier;

    private final S3CredentialsResolver s3CredentialsResolver;

    public S3ObjectIO(S3ClientSupplier s3clientSupplier, S3CredentialsResolver s3CredentialsResolver) {
        this.s3clientSupplier = s3clientSupplier;
        this.s3CredentialsResolver = s3CredentialsResolver;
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

    private static String withoutLeadingSlash(StorageUri uri) {
        String path = uri.requiredPath();
        return path.startsWith("/") ? path.substring(1) : path;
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
        return Stream.concat(Stream.of(storageLocations.warehouseLocation()), Stream.concat(storageLocations.writeableLocations().stream(), storageLocations.readonlyLocations().stream())).filter(uri -> isS3scheme(uri.scheme())).map(StorageUri::toString).map(S3Utils::normalizeS3Scheme).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Override
    public void trinoSampleConfig(StorageUri warehouse, Map<String, String> icebergConfig, BiConsumer<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    S3BucketOptions icebergConfigOverrides(StorageUri warehouse, BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void icebergConfigDefaults(StorageUri warehouse, BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
