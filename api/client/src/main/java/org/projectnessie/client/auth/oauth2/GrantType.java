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

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Locale;

public enum GrantType {

    CLIENT_CREDENTIALS(Constants.CLIENT_CREDENTIALS) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    PASSWORD(Constants.PASSWORD) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    AUTHORIZATION_CODE(Constants.AUTHORIZATION_CODE) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    DEVICE_CODE(Constants.DEVICE_CODE) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    REFRESH_TOKEN(Constants.REFRESH_TOKEN) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    TOKEN_EXCHANGE(Constants.TOKEN_EXCHANGE) {

        @Override
        Flow newFlow(OAuth2ClientConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    private final String canonicalName;

    GrantType(String canonicalName) {
        this.canonicalName = canonicalName;
    }

    @JsonValue
    public String canonicalName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GrantType fromConfigName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract Flow newFlow(OAuth2ClientConfig config);

    public boolean requiresUserInteraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Constants {

        public static final String CLIENT_CREDENTIALS = "client_credentials";

        public static final String PASSWORD = "password";

        public static final String AUTHORIZATION_CODE = "authorization_code";

        public static final String DEVICE_CODE = "urn:ietf:params:oauth:grant-type:device_code";

        public static final String REFRESH_TOKEN = "refresh_token";

        public static final String TOKEN_EXCHANGE = "urn:ietf:params:oauth:grant-type:token-exchange";
    }
}
