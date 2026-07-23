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

import static java.lang.String.format;
import static java.util.regex.Pattern.quote;
import static org.projectnessie.catalog.files.gcs.GcsClients.buildCredentials;
import com.google.auth.Credentials;
import com.google.auth.http.HttpTransportFactory;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.CredentialAccessBoundary;
import com.google.auth.oauth2.CredentialAccessBoundary.AccessBoundaryRule.AvailabilityCondition;
import com.google.auth.oauth2.DownscopedCredentials;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.OAuth2Credentials;
import com.google.cloud.storage.Storage;
import com.google.common.annotations.VisibleForTesting;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.projectnessie.catalog.files.api.StorageLocations;
import org.projectnessie.catalog.files.config.GcsBucketOptions;
import org.projectnessie.catalog.files.config.GcsConfig;
import org.projectnessie.catalog.files.config.GcsDownscopedCredentials;
import org.projectnessie.catalog.files.config.GcsOptions;
import org.projectnessie.catalog.secrets.SecretsProvider;
import org.projectnessie.catalog.secrets.TokenSecret;
import org.projectnessie.storage.uri.StorageUri;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GcsStorageSupplier {

    private static final Logger LOGGER = LoggerFactory.getLogger(GcsStorageSupplier.class);

    // Suitable for both old object-storage layout (before Iceberg 1.7.0) and new (since 1.7.0)
    static final String RANDOMIZED_PART = "([A-Za-z0-9=]+/|[01]{4}/[01]{4}/[01]{4}/[01]{8}/)?";

    private final HttpTransportFactory httpTransportFactory;

    private final GcsConfig gcsConfig;

    private final GcsOptions gcsOptions;

    private final SecretsProvider secretsProvider;

    public GcsStorageSupplier(HttpTransportFactory httpTransportFactory, GcsConfig gcsConfig, GcsOptions gcsOptions, SecretsProvider secretsProvider) {
        this.httpTransportFactory = httpTransportFactory;
        this.gcsConfig = gcsConfig;
        this.gcsOptions = gcsOptions;
        this.secretsProvider = secretsProvider;
    }

    GcsOptions gcsOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    SecretsProvider secretsProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GcsBucketOptions bucketOptions(StorageUri location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Storage forLocation(GcsBucketOptions bucketOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TokenSecret> generateDelegationToken(StorageLocations storageLocations, GcsBucketOptions gcsBucketOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static CredentialAccessBoundary generateAccessBoundaryRules(StorageLocations storageLocations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resourceNameBucketPathExpression(String bucket, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String quoteForCelString(String str) {
        String quoted = quote(str);
        StringBuilder sb = new StringBuilder(quoted.length() * 3 / 2);
        int l = quoted.length();
        for (int i = 0; i < l; i++) {
            char c = quoted.charAt(i);
            switch(c) {
                case '\'' ->
                    sb.append("\\'");
                case '\"' ->
                    sb.append("\\\"");
                case '\\' ->
                    sb.append("\\\\");
                default ->
                    sb.append(c);
            }
        }
        return sb.toString();
    }

    private static Optional<CredentialAccessBoundary.AccessBoundaryRule.Builder> accessBoundaryRuleForBucket(Map<String, List<String>> conditionsMap, String bucket) {
        List<String> conditions = conditionsMap.get(bucket);
        if (conditions == null || conditions.isEmpty()) {
            return Optional.empty();
        }
        CredentialAccessBoundary.AccessBoundaryRule.Builder builder = CredentialAccessBoundary.AccessBoundaryRule.newBuilder();
        builder.setAvailableResource(bucketResource(bucket));
        builder.setAvailabilityCondition(AvailabilityCondition.newBuilder().setExpression(String.join(" || ", conditions)).build());
        return Optional.of(builder);
    }

    private static String bucketResource(String bucket) {
        return "//storage.googleapis.com/projects/_/buckets/" + bucket;
    }
}
