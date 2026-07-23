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
package org.projectnessie.catalog.secrets;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.Optional;

/**
 * Represents a "token" with an optional expiration.
 */
public interface TokenSecret extends Secret {

    /**
     * Name of the map-key used in the argument to {@link #tokenSecret(Map)} for the value for {@link
     * #token()}.
     */
    String JSON_TOKEN = "token";

    /**
     * Name of the map-key used in the argument to {@link #tokenSecret(Map)} for the value for {@link
     * #expiresAt()} parsed using {@link Instant#parse(CharSequence)}.
     */
    String JSON_EXPIRES_AT = "expiresAt";

    @Nonnull
    String token();

    @Nonnull
    Optional<Instant> expiresAt();

    @Override
    default Map<String, String> asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TokenSecret tokenSecret(@Nonnull String token, @Nullable Instant expiresAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TokenSecret tokenSecret(@Nonnull Map<String, String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
