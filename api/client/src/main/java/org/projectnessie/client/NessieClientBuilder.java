/*
 * Copyright (C) 2020 Dremio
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
package org.projectnessie.client;

import static java.util.Collections.singleton;
import static java.util.Locale.ROOT;
import static org.projectnessie.client.NessieConfigConstants.CONF_CONNECT_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_ENABLE_API_COMPATIBILITY_CHECK;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_CLIENT_NAME;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_COMMIT_AUTHORS;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_COMMIT_MESSAGE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_COMMIT_SIGNED_OFF_BY;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_DISABLE_COMPRESSION;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SNI_HOSTS;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SNI_MATCHER;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SSL_CIPHER_SUITES;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SSL_NO_CERTIFICATE_VERIFICATION;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SSL_PROTOCOLS;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_TRACING;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_URI;
import static org.projectnessie.client.NessieConfigConstants.CONF_READ_TIMEOUT;
import static org.projectnessie.client.config.NessieClientConfigSources.defaultConfigSources;
import static org.projectnessie.client.config.NessieClientConfigSources.emptyConfigSource;
import static org.projectnessie.client.config.NessieClientConfigSources.systemPropertiesConfigSource;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nonnull;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.client.auth.NessieAuthentication;
import org.projectnessie.client.auth.NessieAuthenticationProvider;
import org.projectnessie.client.config.NessieClientConfigSource;
import org.projectnessie.client.config.NessieClientConfigSources;

/**
 * {@link NessieApi} builder interface.
 */
public interface NessieClientBuilder {

    /**
     * The name of the Nessie client implementation, for example {@code HTTP} for the HTTP/REST
     * client.
     */
    String name();

    default Set<String> names() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Priority ordinal used to select the most relevant {@link NessieClientBuilder} implementation.
     */
    int priority();

    <I extends NessieClientBuilder> I asInstanceOf(Class<I> builderInterfaceType);

    @CanIgnoreReturnValue
    NessieClientBuilder withApiCompatibilityCheck(boolean enable);

    /**
     * Same semantics as {@link #fromConfig(Function)}, uses the system properties.
     *
     * @return {@code this}
     * @see #fromConfig(Function)
     * @deprecated Use {@link #fromConfig(Function)} with config sources from {@link
     *     NessieClientConfigSources}, preferably {@link
     *     NessieClientConfigSources#defaultConfigSources()}.
     */
    @CanIgnoreReturnValue
    @Deprecated
    NessieClientBuilder fromSystemProperties();

    /**
     * Configure this HttpClientBuilder instance using a configuration object and standard Nessie
     * configuration keys defined by the constants defined in {@link NessieConfigConstants}.
     * Non-{@code null} values returned by the {@code configuration}-function will override previously
     * configured values.
     *
     * <p>Calls {@link #withAuthenticationFromConfig(Function)}.
     *
     * @param configuration The function that returns a configuration value for a configuration key.
     * @return {@code this}
     * @see NessieClientConfigSources
     * @see #withAuthenticationFromConfig(Function)
     */
    @CanIgnoreReturnValue
    NessieClientBuilder fromConfig(Function<String, String> configuration);

    /**
     * Configure only authentication in this HttpClientBuilder instance using a configuration object
     * and standard Nessie configuration keys defined by the constants defined in {@link
     * NessieConfigConstants}.
     *
     * @param configuration The function that returns a configuration value for a configuration key.
     * @return {@code this}
     * @see #fromConfig(Function)
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withAuthenticationFromConfig(Function<String, String> configuration);

    /**
     * Sets the {@link NessieAuthentication} instance to be used.
     *
     * @param authentication authentication for this client
     * @return {@code this}
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withAuthentication(NessieAuthentication authentication);

    @CanIgnoreReturnValue
    NessieClientBuilder withTracing(boolean tracing);

    /**
     * Set the Nessie server URI. A server URI must be configured.
     *
     * @param uri server URI
     * @return {@code this}
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withUri(URI uri);

    /**
     * Convenience method for {@link #withUri(URI)} taking a string.
     *
     * @param uri server URI
     * @return {@code this}
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withUri(String uri);

    /**
     * Sets the read-timeout in milliseconds for remote requests.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withReadTimeout(int readTimeoutMillis);

    /**
     * Sets the connect-timeout in milliseconds for remote requests.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withConnectionTimeout(int connectionTimeoutMillis);

    /**
     * Disables compression for remote requests.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withDisableCompression(boolean disableCompression);

    /**
     * Optional, disables certificate verifications, if set to {@code true}. Can be useful for testing
     * purposes, not recommended for production systems.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withSSLCertificateVerificationDisabled(boolean certificateVerificationDisabled);

    /**
     * Optionally configure a specific {@link SSLContext}, currently only the Java 11+ accepts this
     * option.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withSSLContext(SSLContext sslContext);

    /**
     * Optionally configure specific {@link SSLParameters}.
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withSSLParameters(SSLParameters sslParameters);

    /**
     * Optionally configure additional HTTP headers.
     *
     * @param header header name
     * @param value header value
     */
    @CanIgnoreReturnValue
    NessieClientBuilder withHttpHeader(String header, String value);

    /**
     * Registers a future to cancel an ongoing, blocking client setup.
     *
     * <p>When using "blocking" authentication, for example OAuth2 device or code flows, is being
     * used, users may want to cancel an ongoing authentication. An application can register a
     * callback that can be called asynchronously, for example from a SIGINT handler.
     *
     * <p>To implement cancellation:
     *
     * <pre>{@code
     * CompletableFuture<?> cancel = new CompletableFuture<>();
     *
     * registerYourInterruptHandler(cancel::complete);
     *
     * NessieClientBuilder.createClientBuilderFromSystemSettings(...)
     *   .withCancellationFuture(cancel);
     * }</pre>
     */
    @SuppressWarnings("unused")
    @CanIgnoreReturnValue
    NessieClientBuilder withCancellationFuture(CompletionStage<?> cancellationFuture);

    /**
     * Builds a new {@link NessieApi}.
     *
     * @return A new {@link NessieApi}.
     */
    <API extends NessieApi> API build(Class<API> apiContract);

    static NessieClientBuilder createClientBuilderFromSystemSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieClientBuilder createClientBuilderFromSystemSettings(NessieClientConfigSource mainConfigSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @jakarta.annotation.Nonnull
    static NessieClientBuilder createClientBuilder(String clientName, String clientBuilderImpl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience base class for implementations of {@link NessieClientBuilder}.
     */
    abstract class AbstractNessieClientBuilder implements NessieClientBuilder {

        @Override
        @Deprecated
        @SuppressWarnings({ "InlineMeSuggester" })
        public NessieClientBuilder fromSystemProperties() {
            return fromConfig(systemPropertiesConfigSource().asFunction());
        }

        @Override
        public NessieClientBuilder fromConfig(Function<String, String> configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withAuthenticationFromConfig(Function<String, String> configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withUri(String uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <I extends NessieClientBuilder> I asInstanceOf(Class<I> builderInterfaceType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withApiCompatibilityCheck(boolean enable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withAuthentication(NessieAuthentication authentication) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withTracing(boolean tracing) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withUri(URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withReadTimeout(int readTimeoutMillis) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withConnectionTimeout(int connectionTimeoutMillis) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withDisableCompression(boolean disableCompression) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withSSLCertificateVerificationDisabled(boolean certificateVerificationDisabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withSSLContext(SSLContext sslContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withSSLParameters(SSLParameters sslParameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withHttpHeader(String header, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieClientBuilder withCancellationFuture(CompletionStage<?> cancellationFuture) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
