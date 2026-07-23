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

import static org.projectnessie.catalog.files.s3.S3Utils.newCredentialsProvider;
import static org.projectnessie.catalog.secrets.SecretType.KEY;
import static software.amazon.awssdk.http.SdkHttpConfigurationOption.TRUST_ALL_CERTIFICATES;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.projectnessie.catalog.files.config.S3BucketOptions;
import org.projectnessie.catalog.files.config.S3Config;
import org.projectnessie.catalog.secrets.KeySecret;
import org.projectnessie.catalog.secrets.SecretsProvider;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.http.SdkHttpClient;
import software.amazon.awssdk.http.TlsTrustManagersProvider;
import software.amazon.awssdk.http.apache.ApacheHttpClient;
import software.amazon.awssdk.internal.http.AbstractFileStoreTlsKeyManagersProvider;
import software.amazon.awssdk.utils.AttributeMap;
import software.amazon.awssdk.utils.Validate;

public class S3Clients {

    public static SdkHttpClient apacheHttpClient(S3Config s3Config, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AwsCredentialsProvider serverCredentialsProvider(S3BucketOptions bucketOptions, S3Sessions sessions, SecretsProvider secretsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class FileStoreTlsTrustManagersProvider implements TlsTrustManagersProvider {

        private final Path path;

        private final String type;

        private final char[] password;

        FileStoreTlsTrustManagersProvider(Path path, String type, char[] password) {
            this.path = path;
            this.type = type;
            this.password = password;
        }

        @Override
        public TrustManager[] trustManagers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class FileStoreTlsKeyManagersProvider extends AbstractFileStoreTlsKeyManagersProvider {

        private final Path storePath;

        private final String storeType;

        private final char[] password;

        FileStoreTlsKeyManagersProvider(Path storePath, String storeType, char[] password) {
            this.storePath = Validate.paramNotNull(storePath, "storePath");
            this.storeType = Validate.paramNotBlank(storeType, "storeType");
            this.password = password;
        }

        @Override
        public KeyManager[] keyManagers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
