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
package org.projectnessie.catalog.files.s3;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Objects.requireNonNull;
import java.net.URI;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.projectnessie.catalog.files.config.S3AuthType;
import org.projectnessie.catalog.files.config.S3BucketOptions;
import org.projectnessie.catalog.secrets.BasicCredentials;
import org.projectnessie.catalog.secrets.SecretType;
import org.projectnessie.catalog.secrets.SecretsProvider;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;

public final class S3Utils {

    private static final Pattern S3_HOST_PATTERN = Pattern.compile("^((.+)\\.)?s3[.-]([a-z0-9-]+)\\..*");

    // This matches any of
    //   /bucket
    //   /bucket/path
    // but not
    //   /bucket/
    private static final Pattern S3_PATH_PATTERN = Pattern.compile("^/([^/]+)(/.+|$)");

    private static final AwsCredentialsProvider DEFAULT_CREDENTIALS_PROVIDER = DefaultCredentialsProvider.builder().build();

    private S3Utils() {
    }

    public static Optional<String> extractBucketName(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isS3scheme(String scheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizeS3Scheme(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Optional<String> extractBucketFromHttpUri(URI uri) {
        String host = uri.getHost();
        checkArgument(host != null, "No host in non-s3 scheme URI: '%s'", uri);
        Matcher matcher = S3_HOST_PATTERN.matcher(host);
        if (matcher.matches()) {
            // A host with a URI using either "s3-region" or "s3.region" syntax
            String bucket = matcher.group(2);
            if (bucket != null) {
                return Optional.of(bucket);
            }
        }
        String path = uri.getPath();
        matcher = S3_PATH_PATTERN.matcher(path);
        return Optional.ofNullable(matcher.matches() ? matcher.group(1) : null);
    }

    private static Optional<String> extractBucketFromS3Uri(URI uri) {
        String auth = uri.getAuthority();
        return Optional.ofNullable(auth);
    }

    public static String asS3Location(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String iamEscapeString(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AwsCredentialsProvider newCredentialsProvider(S3AuthType authType, S3BucketOptions bucketOptions, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
