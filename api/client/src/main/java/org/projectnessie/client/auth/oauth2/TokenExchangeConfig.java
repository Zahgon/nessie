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
package org.projectnessie.client.auth.oauth2;

import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_ACTOR_TOKEN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_ACTOR_TOKEN_TYPE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_AUDIENCE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_RESOURCE;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_SUBJECT_TOKEN;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_SUBJECT_TOKEN_TYPE;
import static org.projectnessie.client.NessieConfigConstants.CURRENT_ACCESS_TOKEN;
import static org.projectnessie.client.NessieConfigConstants.CURRENT_REFRESH_TOKEN;
import static org.projectnessie.client.NessieConfigConstants.NO_TOKEN;
import static org.projectnessie.client.auth.oauth2.OAuth2ClientConfig.applyConfigOption;
import static org.projectnessie.client.auth.oauth2.TypedToken.URN_ACCESS_TOKEN;
import static org.projectnessie.client.auth.oauth2.TypedToken.URN_REFRESH_TOKEN;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.net.URI;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.immutables.value.Value;
import org.projectnessie.client.NessieConfigConstants;

/**
 * Configuration for OAuth2 token exchange.
 *
 * <p>STILL IN BETA. API MAY CHANGE.
 */
@Value.Immutable
public interface TokenExchangeConfig {

    static TokenExchangeConfig fromConfigSupplier(Function<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default URI getRequestedTokenType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A URI that indicates the target service or resource where the client intends to use the
     * requested security token.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_RESOURCE
     */
    Optional<URI> getResource();

    /**
     * The logical name of the target service where the client intends to use the requested security
     * token. This serves a purpose similar to the resource parameter but with the client providing a
     * logical name for the target service.
     *
     * @see NessieConfigConstants#CONF_NESSIE_OAUTH2_TOKEN_EXCHANGE_AUDIENCE
     */
    Optional<String> getAudience();

    @Value.Default
    @Value.Auxiliary
    default BiFunction<AccessToken, RefreshToken, TypedToken> getSubjectTokenProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @Value.Auxiliary
    default BiFunction<AccessToken, RefreshToken, TypedToken> getActorTokenProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TokenExchangeConfig.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Builder {

        @CanIgnoreReturnValue
        Builder requestedTokenType(URI tokenType);

        @CanIgnoreReturnValue
        Builder resource(URI resource);

        @CanIgnoreReturnValue
        Builder audience(String audience);

        @CanIgnoreReturnValue
        Builder subjectTokenProvider(BiFunction<AccessToken, RefreshToken, TypedToken> provider);

        @CanIgnoreReturnValue
        Builder actorTokenProvider(BiFunction<AccessToken, RefreshToken, TypedToken> provider);

        @CanIgnoreReturnValue
        default Builder subjectToken(TypedToken token) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        default Builder actorToken(TypedToken token) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        TokenExchangeConfig build();
    }
}
