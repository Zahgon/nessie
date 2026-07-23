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
package org.projectnessie.client.auth;

import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_AUTH_TYPE;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.ServiceLoader;
import java.util.function.Function;

/**
 * Base interface for different authentication methods like "basic" (username + plain password),
 * bearer token, etc.
 */
public interface NessieAuthenticationProvider {

    static NessieAuthentication fromConfig(Function<String, String> configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The authentication type discriminator. If authentication is configured via properties, like
     * {@link org.projectnessie.client.NessieClientBuilder#fromConfig(Function)}/{@link
     * org.projectnessie.client.NessieClientBuilder#withAuthenticationFromConfig(Function)}, set the a
     * {@link NessieAuthenticationProvider} instance is used, if {@link
     * org.projectnessie.client.NessieConfigConstants#CONF_NESSIE_AUTH_TYPE} equals the value returned
     * by this method.
     */
    String getAuthTypeValue();

    /**
     * Build the implementation that provides authentication credentials using the given parameters.
     *
     * <p>The implementation must throw appropriate exceptions, like {@link NullPointerException} or
     * {@link IllegalArgumentException} with proper and readable explanations, if mandatory
     * configuration options are missing or have wrong/incompatible/invalid values.
     */
    NessieAuthentication build(Function<String, String> configSupplier);
}
