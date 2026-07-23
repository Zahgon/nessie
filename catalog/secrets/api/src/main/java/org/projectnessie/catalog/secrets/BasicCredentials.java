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
import java.util.Map;

/**
 * Represents a name + secret pair.
 */
public interface BasicCredentials extends Secret {

    /**
     * Name of the map-key used in the argument to {@link #basicCredentials(Map)} for the value for
     * {@link #name()}.
     */
    String JSON_NAME = "name";

    /**
     * Name of the map-key used in the argument to {@link #basicCredentials(Map)} for the value for
     * {@link #secret()}.
     */
    String JSON_SECRET = "secret";

    @Nonnull
    String name();

    @Nonnull
    String secret();

    @Override
    default Map<String, String> asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BasicCredentials basicCredentials(@Nonnull String name, @Nonnull String secret) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BasicCredentials basicCredentials(@Nonnull Map<String, String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
