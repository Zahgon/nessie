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
package org.projectnessie.client.config;

import static java.lang.Boolean.parseBoolean;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_CLIENT_API_VERSION;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTH_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_ID;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_SCOPES;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_SECRET;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEFAULT_ACCESS_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_URI;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.stream.Collectors;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.projectnessie.client.NessieConfigConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Provides functionality to retrieve configuration values from various sources, like Java
 * properties, maps and environment variables.
 *
 * <p>Note that the current implementation does not need any additional libraries. If there is a
 * need for advanced features like config encryption or expressions, the implementation might start
 * using SmallRye-Config.
 */
public final class NessieClientConfigSources {

    // Keep the anonymous classes, do not use lambdas, because Quarkus tests use xstream for deep
    // cloning, which does not work with lambdas.
    private static final Logger LOGGER = LoggerFactory.getLogger(NessieClientConfigSources.class);

    private static final NessieClientConfigSource EMPTY_CONFIG_SOURCE = new NessieClientConfigSource() {

        @Nullable
        @jakarta.annotation.Nullable
        @Override
        public String getValue(@Nonnull @jakarta.annotation.Nonnull String key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private NessieClientConfigSources() {
    }

    public static NessieClientConfigSource dotEnvFileConfigSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource nessieClientConfigFileConfigSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource systemEnvironmentConfigSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource systemPropertiesConfigSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource environmentFileConfigSource(Path envFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource environmentConfigSource(Map<String, String> environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource propertiesFileConfigSource(Path propertiesFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource propertiesConfigSource(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource mapConfigSource(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String propertyNameToEnvironmentName(String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource defaultConfigSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieClientConfigSource fromIcebergRestCatalogProperties(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resolveTokenLifespan(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resolveOAuthScope(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Credential resolveCredential(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resolveViaEnvironment(Map<String, String> properties, String property, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Credential parseIcebergCredential(String credential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Credential {

        final String clientId;

        final String secret;

        Credential(String clientId, String secret) {
            this.clientId = clientId;
            this.secret = secret;
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static NessieClientConfigSource emptyConfigSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Path dotEnvFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Path nessieClientConfigFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Properties loadProperties(Path propertiesFile) {
        Properties props = new Properties();
        try (BufferedReader input = Files.newBufferedReader(propertiesFile)) {
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return props;
    }
}
