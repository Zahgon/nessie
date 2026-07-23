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

import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import org.projectnessie.client.auth.NessieAuthenticationProvider;
import org.projectnessie.client.http.HttpAuthentication;
import org.projectnessie.client.http.HttpClient;
import org.projectnessie.client.http.RequestContext;

public class OAuth2AuthenticationProvider implements NessieAuthenticationProvider {

    public static final String AUTH_TYPE_VALUE = "OAUTH2";

    @Override
    public String getAuthTypeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpAuthentication build(Function<String, String> configSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OAuth2Authenticator newAuthenticator(Function<String, String> configSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OAuth2Authenticator newAuthenticator(OAuth2AuthenticatorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HttpAuthentication create(OAuth2AuthenticatorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HttpAuthentication create(OAuth2Authenticator authenticator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class OAuth2Authentication implements HttpAuthentication {

        private final OAuth2Authenticator authenticator;

        OAuth2Authentication(OAuth2Authenticator authenticator) {
            Objects.requireNonNull(authenticator, "OAuth2Authenticator must not be null for authentication type " + AUTH_TYPE_VALUE);
            this.authenticator = authenticator;
        }

        @Override
        public void start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public HttpAuthentication copy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void applyToHttpClient(HttpClient.Builder client) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void applyToHttpRequest(RequestContext context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
