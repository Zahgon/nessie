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

import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTHORIZATION_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTHORIZATION_CODE_FLOW_WEB_PORT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_AUTH_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_BACKGROUND_THREAD_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_ID;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_SCOPES;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_CLIENT_SECRET;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEFAULT_ACCESS_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEFAULT_REFRESH_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEVICE_AUTH_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEVICE_CODE_FLOW_POLL_INTERVAL;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_DEVICE_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_EXTRA_PARAMS;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_GRANT_TYPE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_ISSUER_URL;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_PASSWORD;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_PREEMPTIVE_TOKEN_REFRESH_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_REFRESH_SAFETY_WINDOW;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_ENDPOINT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_USERNAME;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_AUTHORIZATION_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_BACKGROUND_THREAD_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_DEFAULT_ACCESS_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_DEFAULT_REFRESH_TOKEN_LIFESPAN;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_DEVICE_CODE_FLOW_POLL_INTERVAL;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_DEVICE_CODE_FLOW_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_PREEMPTIVE_TOKEN_REFRESH_IDLE_TIMEOUT;
import static org.projectnessie.client.NessieConfigConstants.DEFAULT_REFRESH_SAFETY_WINDOW;
import static org.projectnessie.client.auth.oauth2.OAuth2ClientConfig.applyConfigOption;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.net.URI;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.net.ssl.SSLContext;
import org.immutables.value.Value;
import org.projectnessie.client.NessieConfigConstants;

/**
 * Configuration options for {@link OAuth2Authenticator}.
 */
@Value.Immutable(lazyhash = true)
public interface OAuth2AuthenticatorConfig {

    static OAuth2AuthenticatorConfig fromConfigSupplier(Function<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("StringSplitter")
    static Map<String, String> parseExtraParams(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The root URL of the OpenID Connect identity issuer provider, which will be used for discovering
     * supported endpoints and their locations.
     *
     * <p>Endpoint discovery is performed using the OpenID Connect Discovery metadata published by the
     * issuer. See <a href="https://openid.net/specs/openid-connect-discovery-1_0.html">OpenID Connect
     * Discovery 1.0</a> for more information.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_ISSUER_URL
     */
    Optional<URI> getIssuerUrl();

    /**
     * The OAuth2 token endpoint. Either this or {@link #getIssuerUrl()} must be set.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_TOKEN_ENDPOINT
     */
    Optional<URI> getTokenEndpoint();

    /**
     * The OAuth2 authorization endpoint. Either this or {@link #getIssuerUrl()} must be set, if the
     * grant type is {@link GrantType#AUTHORIZATION_CODE}.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_AUTH_ENDPOINT
     */
    Optional<URI> getAuthEndpoint();

    /**
     * The OAuth2 device authorization endpoint. Either this or {@link #getIssuerUrl()} must be set,
     * if the grant type is {@link GrantType#DEVICE_CODE}.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_DEVICE_AUTH_ENDPOINT
     */
    Optional<URI> getDeviceAuthEndpoint();

    @Value.Default
    default GrantType getGrantType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The OAuth2 client ID. Must be set.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_CLIENT_ID
     */
    String getClientId();

    /**
     * The OAuth2 static client secret. Either this attribute or {@link #getClientSecretSupplier()}
     * must be set, if a client secret is required by the IdP.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_CLIENT_SECRET
     */
    @Value.Redacted
    Optional<Secret> getClientSecret();

    /**
     * The OAuth2 client secret supplier. Either this attribute or {@link #getClientSecret()} must be
     * set, if a client secret is required by the IdP.
     */
    @Value.Redacted
    Optional<Supplier<String>> getClientSecretSupplier();

    /**
     * The OAuth2 username. Only relevant for {@link GrantType#PASSWORD} grant type.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_USERNAME
     */
    Optional<String> getUsername();

    /**
     * The OAuth2 static password. Only relevant for {@link GrantType#PASSWORD} grant type. Either
     * this attribute or {@link #getPasswordSupplier()} must be set if a password is required.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_PASSWORD
     */
    @Value.Redacted
    Optional<Secret> getPassword();

    /**
     * The OAuth2 password supplier. Only relevant for {@link GrantType#PASSWORD} grant type. Either
     * this attribute or {@link #getPassword()} must be set if a password is required.
     */
    @Value.Redacted
    Optional<Supplier<String>> getPasswordSupplier();

    @Value.Derived
    @Deprecated
    default Optional<String> getScope() {
        return getScopes().stream().reduce((a, b) -> a + " " + b);
    }

    /**
     * The OAuth2 scopes. Optional.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_CLIENT_SCOPES
     */
    List<String> getScopes();

    /**
     * Additional parameters to be included in the request. This is useful for custom parameters that
     * are not covered by the standard OAuth2.0 specification.
     */
    Map<String, String> getExtraRequestParameters();

    @SuppressWarnings("DeprecatedIsStillUsed")
    @Deprecated
    @Value.Default
    default boolean getTokenExchangeEnabled() {
        return true;
    }

    @Value.Default
    default TokenExchangeConfig getTokenExchangeConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default ImpersonationConfig getImpersonationConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getDefaultAccessTokenLifespan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getDefaultRefreshTokenLifespan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getRefreshSafetyWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getPreemptiveTokenRefreshIdleTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getBackgroundThreadIdleTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getAuthorizationCodeFlowTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The port to use for the local web server that listens for the authorization code.
     *
     * <p>When running a client inside a container make sure to specify a port and forward the port to
     * the container host.
     *
     * <p>If not set or set to zero, a random port from the dynamic client port range will be used.
     * Only relevant when using the {@link GrantType#AUTHORIZATION_CODE} grant type.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_AUTHORIZATION_CODE_FLOW_WEB_PORT
     */
    OptionalInt getAuthorizationCodeFlowWebServerPort();

    @Value.Default
    default Duration getDeviceCodeFlowTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Duration getDeviceCodeFlowPollInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The SSL context to use for HTTPS connections to the authentication provider, if the server uses
     * a self-signed certificate or a certificate signed by a CA that is not in the default trust
     * store of the JVM. Optional; if not set, the default SSL context is used.
     */
    Optional<SSLContext> getSslContext();

    @Value.Default
    default ObjectMapper getObjectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The executor to use for background tasks such as refreshing tokens. Defaults to a thread pool
     * with daemon threads, and a single thread initially. The pool will grow as needed and can also
     * shrink to zero threads if no activity is detected for {@link
     * #getBackgroundThreadIdleTimeout()}.
     */
    Optional<ScheduledExecutorService> getExecutor();

    static OAuth2AuthenticatorConfig.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Builder {

        @CanIgnoreReturnValue
        Builder from(OAuth2AuthenticatorConfig config);

        @CanIgnoreReturnValue
        Builder issuerUrl(URI issuerUrl);

        @CanIgnoreReturnValue
        Builder tokenEndpoint(URI tokenEndpoint);

        @CanIgnoreReturnValue
        Builder authEndpoint(URI authEndpoint);

        @CanIgnoreReturnValue
        Builder deviceAuthEndpoint(URI deviceAuthEndpoint);

        @CanIgnoreReturnValue
        Builder grantType(GrantType grantType);

        @CanIgnoreReturnValue
        Builder clientId(String clientId);

        @CanIgnoreReturnValue
        Builder clientSecret(Secret clientSecret);

        @CanIgnoreReturnValue
        default Builder clientSecret(String clientSecret) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        Builder clientSecretSupplier(Supplier<String> clientSecret);

        @CanIgnoreReturnValue
        Builder username(String username);

        @CanIgnoreReturnValue
        Builder password(Secret password);

        @CanIgnoreReturnValue
        default Builder password(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        Builder passwordSupplier(Supplier<String> password);

        @CanIgnoreReturnValue
        @Deprecated
        default Builder scope(String scope) {
            Arrays.stream(scope.split(" ")).forEach(this::addScope);
            return this;
        }

        @CanIgnoreReturnValue
        Builder addScope(String scope);

        @CanIgnoreReturnValue
        Builder addScopes(String... scopes);

        @CanIgnoreReturnValue
        Builder scopes(Iterable<String> scopes);

        @CanIgnoreReturnValue
        Builder extraRequestParameters(Map<String, ? extends String> extraRequestParameters);

        @Deprecated
        @CanIgnoreReturnValue
        Builder tokenExchangeEnabled(boolean tokenExchangeEnabled);

        @CanIgnoreReturnValue
        Builder tokenExchangeConfig(TokenExchangeConfig tokenExchangeConfig);

        @CanIgnoreReturnValue
        Builder impersonationConfig(ImpersonationConfig tokenExchangeConfig);

        @CanIgnoreReturnValue
        Builder defaultAccessTokenLifespan(Duration defaultAccessTokenLifespan);

        @CanIgnoreReturnValue
        Builder defaultRefreshTokenLifespan(Duration defaultRefreshTokenLifespan);

        @CanIgnoreReturnValue
        Builder refreshSafetyWindow(Duration refreshSafetyWindow);

        @CanIgnoreReturnValue
        Builder preemptiveTokenRefreshIdleTimeout(Duration preemptiveTokenRefreshIdleTimeout);

        @CanIgnoreReturnValue
        Builder backgroundThreadIdleTimeout(Duration backgroundThreadIdleTimeout);

        @CanIgnoreReturnValue
        Builder authorizationCodeFlowTimeout(Duration authorizationCodeFlowTimeout);

        @CanIgnoreReturnValue
        Builder authorizationCodeFlowWebServerPort(int authorizationCodeFlowWebServerPort);

        @CanIgnoreReturnValue
        Builder deviceCodeFlowTimeout(Duration deviceCodeFlowTimeout);

        @CanIgnoreReturnValue
        Builder deviceCodeFlowPollInterval(Duration deviceCodeFlowPollInterval);

        @CanIgnoreReturnValue
        Builder sslContext(SSLContext sslContext);

        @CanIgnoreReturnValue
        Builder objectMapper(ObjectMapper objectMapper);

        @CanIgnoreReturnValue
        Builder executor(ScheduledExecutorService executor);

        OAuth2AuthenticatorConfig build();
    }
}
