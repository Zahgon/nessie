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
package org.projectnessie.client.auth.oauth2;

import static java.lang.String.format;
import static java.lang.String.join;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTHORIZATION_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTHORIZATION_CODE_FLOW_WEB_PORT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTH_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_BACKGROUND_THREAD_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_ID;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_SECRET;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEFAULT_ACCESS_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEVICE_CODE_FLOW_POLL_INTERVAL;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEVICE_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE_AUTHORIZATION_CODE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE_CLIENT_CREDENTIALS;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE_DEVICE_CODE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE_PASSWORD;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE_TOKEN_EXCHANGE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_IMPERSONATION_ENABLED;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_ISSUER_URL;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_PASSWORD;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_PREEMPTIVE_TOKEN_REFRESH_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_REFRESH_SAFETY_WINDOW;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_USERNAME;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;
import java.io.PrintStream;
import java.net.URI;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.net.ssl.SSLContext;
import org.immutables.value.Value;
import org.projectnessie.client.auth.BasicAuthenticationProvider;
import org.projectnessie.client.http.HttpAuthentication;
import org.projectnessie.client.http.HttpClient;

/**
 * Subtype of {@link OAuth2AuthenticatorConfig} that contains configuration options that are not
 * exposed to the user. Most of the configuration options are defaults and/or guardrails, and their
 * values can only be changed during tests.
 */
@Value.Immutable
@SuppressWarnings("immutables:subtype")
abstract class OAuth2ClientConfig implements OAuth2AuthenticatorConfig {

    static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    static OAuth2ClientConfig.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Derived
    String getClientName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinDefaultAccessTokenLifespan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinRefreshSafetyWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinPreemptiveTokenRefreshIdleTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinAuthorizationCodeFlowTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinDeviceCodeFlowTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Duration getMinDeviceCodeFlowPollInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    public boolean ignoreDeviceCodeFlowServerPollInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    PrintStream getConsole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    Supplier<Instant> getClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Derived
    boolean isPublicClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Derived
    Optional<Boolean> isImpersonationPublicClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    JsonNode getOpenIdProviderMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    Optional<JsonNode> getImpersonationOpenIdProviderMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    URI getResolvedTokenEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    URI getResolvedAuthEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    URI getResolvedDeviceAuthEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    Optional<URI> getResolvedImpersonationTokenEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    Optional<HttpAuthentication> getBasicAuthentication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    Optional<HttpAuthentication> getImpersonationBasicAuthentication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Lazy
    HttpClient getHttpClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FormatMethod
    private static void check(List<String> violations, String paramKey, boolean cond, @FormatString String msg, Object... args) {
        if (!cond) {
            if (args.length == 0) {
                violations.add(msg + " (" + paramKey + ")");
            } else {
                violations.add(format(msg, args) + " (" + paramKey + ")");
            }
        }
    }

    @Value.Check
    void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void applyConfigOption(Function<String, String> config, String option, Consumer<String> setter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> void applyConfigOption(Function<String, String> config, String option, Consumer<T> setter, Function<String, T> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Builder extends OAuth2AuthenticatorConfig.Builder {

        @CanIgnoreReturnValue
        @Override
        Builder from(OAuth2AuthenticatorConfig config);

        @Override
        Builder issuerUrl(URI issuerUrl);

        @Override
        Builder tokenEndpoint(URI tokenEndpoint);

        @Override
        Builder authEndpoint(URI authEndpoint);

        @Override
        Builder deviceAuthEndpoint(URI deviceAuthEndpoint);

        @Override
        Builder grantType(GrantType grantType);

        @Override
        Builder clientId(String clientId);

        @CanIgnoreReturnValue
        @Override
        Builder clientSecret(Secret clientSecret);

        @CanIgnoreReturnValue
        @Override
        default Builder clientSecret(String clientSecret) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        @Override
        Builder clientSecretSupplier(Supplier<String> clientSecret);

        @Override
        Builder username(String username);

        @CanIgnoreReturnValue
        @Override
        Builder password(Secret password);

        @CanIgnoreReturnValue
        @Override
        default Builder password(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        @Override
        Builder passwordSupplier(Supplier<String> password);

        @Override
        Builder addScope(String scope);

        @Override
        Builder addScopes(String... scopes);

        @Override
        Builder scopes(Iterable<String> scopes);

        @CanIgnoreReturnValue
        @Override
        Builder extraRequestParameters(Map<String, ? extends String> extraRequestParameters);

        @Override
        Builder tokenExchangeConfig(TokenExchangeConfig tokenExchangeConfig);

        @Override
        Builder impersonationConfig(ImpersonationConfig tokenExchangeConfig);

        @Override
        Builder defaultAccessTokenLifespan(Duration defaultAccessTokenLifespan);

        @Override
        Builder defaultRefreshTokenLifespan(Duration defaultRefreshTokenLifespan);

        @Override
        Builder refreshSafetyWindow(Duration refreshSafetyWindow);

        @Override
        Builder preemptiveTokenRefreshIdleTimeout(Duration preemptiveTokenRefreshIdleTimeout);

        @Override
        Builder backgroundThreadIdleTimeout(Duration backgroundThreadIdleTimeout);

        @Override
        Builder authorizationCodeFlowTimeout(Duration authorizationCodeFlowTimeout);

        @Override
        Builder authorizationCodeFlowWebServerPort(int authorizationCodeFlowWebServerPort);

        @Override
        Builder deviceCodeFlowTimeout(Duration deviceCodeFlowTimeout);

        @Override
        Builder deviceCodeFlowPollInterval(Duration deviceCodeFlowPollInterval);

        @Override
        Builder sslContext(SSLContext sslContext);

        @Override
        Builder objectMapper(ObjectMapper objectMapper);

        @Override
        Builder executor(ScheduledExecutorService executor);

        @CanIgnoreReturnValue
        Builder minDefaultAccessTokenLifespan(Duration minDefaultAccessTokenLifespan);

        @CanIgnoreReturnValue
        Builder minRefreshSafetyWindow(Duration minRefreshSafetyWindow);

        @CanIgnoreReturnValue
        Builder minPreemptiveTokenRefreshIdleTimeout(Duration minPreemptiveTokenRefreshIdleTimeout);

        @CanIgnoreReturnValue
        Builder minAuthorizationCodeFlowTimeout(Duration minAuthorizationCodeFlowTimeout);

        @CanIgnoreReturnValue
        Builder minDeviceCodeFlowTimeout(Duration minDeviceCodeFlowTimeout);

        @CanIgnoreReturnValue
        Builder minDeviceCodeFlowPollInterval(Duration minDeviceCodeFlowPollInterval);

        @CanIgnoreReturnValue
        Builder ignoreDeviceCodeFlowServerPollInterval(boolean ignoreDeviceCodeFlowServerPollInterval);

        @CanIgnoreReturnValue
        Builder console(PrintStream console);

        @CanIgnoreReturnValue
        Builder clock(Supplier<Instant> clock);

        @Override
        OAuth2ClientConfig build();
    }
}
