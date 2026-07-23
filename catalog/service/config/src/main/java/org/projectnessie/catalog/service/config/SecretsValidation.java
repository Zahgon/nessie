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
package org.projectnessie.catalog.service.config;

import static org.projectnessie.catalog.secrets.SecretType.BASIC;
import static org.projectnessie.catalog.secrets.SecretType.EXPIRING_TOKEN;
import static org.projectnessie.catalog.secrets.SecretType.KEY;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.projectnessie.catalog.files.config.AdlsFileSystemOptions;
import org.projectnessie.catalog.files.config.AdlsOptions;
import org.projectnessie.catalog.files.config.GcsBucketOptions;
import org.projectnessie.catalog.files.config.GcsOptions;
import org.projectnessie.catalog.files.config.S3BucketOptions;
import org.projectnessie.catalog.files.config.S3Config;
import org.projectnessie.catalog.files.config.S3Options;
import org.projectnessie.catalog.files.config.SecretStore;
import org.projectnessie.catalog.secrets.BasicCredentials;
import org.projectnessie.catalog.secrets.KeySecret;
import org.projectnessie.catalog.secrets.Secret;
import org.projectnessie.catalog.secrets.SecretType;
import org.projectnessie.catalog.secrets.SecretsProvider;
import org.projectnessie.catalog.secrets.TokenSecret;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
public abstract class SecretsValidation {

    public abstract SecretsProvider secretsProvider();

    public static ImmutableSecretsValidation.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateLakehouseConfig(LakehouseConfig lakehouseConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateSmallryeConfigs(SmallryeConfigs smallryeConfigs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateS3Options(S3Options s3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateS3Config(S3Config s3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateS3SecretStore(SecretStore secretStore, String store) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateGcsOptions(GcsOptions gcs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateAdlsOptions(AdlsOptions adls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateS3Bucket(S3BucketOptions b, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<SecretValidationFailure> validateGcsBucket(GcsBucketOptions b, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Collection<SecretValidationFailure> validateAdlsFileSystem(AdlsFileSystemOptions fs, String name) {
        var failures = new ArrayList<SecretValidationFailure>();
        validateSecret(fs.account(), BASIC, List.of("adls", name, "account")).ifPresent(failures::add);
        validateSecret(fs.sasToken(), KEY, List.of("adls", name, "sasToken")).ifPresent(failures::add);
        return failures;
    }

    private Optional<SecretValidationFailure> validateSecret(Optional<URI> uri, SecretType secretType, List<String> propertyPath) {
        if (uri.isEmpty()) {
            return Optional.empty();
        }
        Class<? extends Secret> javaType = switch(secretType) {
            case BASIC ->
                BasicCredentials.class;
            case KEY ->
                KeySecret.class;
            case EXPIRING_TOKEN ->
                TokenSecret.class;
            default ->
                throw new IllegalArgumentException("Invalid secret type: " + secretType);
        };
        try {
            if (secretsProvider().getSecret(uri.get(), secretType, javaType).isPresent()) {
                return Optional.empty();
            }
            return Optional.of(ImmutableSecretValidationFailure.of(propertyPath, uri.get(), FailureCategory.NOT_FOUND, Optional.empty(), "secret does not exist"));
        } catch (Exception e) {
            return Optional.of(ImmutableSecretValidationFailure.of(propertyPath, uri.get(), FailureCategory.TECHNICAL_ERROR, Optional.of(e), e.toString()));
        }
    }

    @NessieImmutable
    public interface SecretValidationFailure {

        List<String> propertyPath();

        URI uri();

        FailureCategory failureCategory();

        Optional<Throwable> failure();

        String message();

        static ImmutableSecretValidationFailure.Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum FailureCategory {

        NOT_FOUND, TECHNICAL_ERROR
    }
}
