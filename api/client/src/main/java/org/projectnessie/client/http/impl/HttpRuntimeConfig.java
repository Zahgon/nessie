/*
 * Copyright (C) 2022 Dremio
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
package org.projectnessie.client.http.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import org.immutables.value.Value;
import org.projectnessie.client.http.HttpAuthentication;
import org.projectnessie.client.http.HttpResponseFactory;
import org.projectnessie.client.http.RequestFilter;
import org.projectnessie.client.http.ResponseFilter;

/**
 * Implementation specific HTTP configuration holder.
 */
@Value.Immutable
public interface HttpRuntimeConfig extends AutoCloseable {

    static ImmutableHttpRuntimeConfig.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Check
    default void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    URI getBaseUri();

    ObjectMapper getMapper();

    @Nullable
    @jakarta.annotation.Nullable
    Class<?> getJsonView();

    HttpResponseFactory responseFactory();

    int getReadTimeoutMillis();

    int getConnectionTimeoutMillis();

    boolean isDisableCompression();

    SSLContext getSslContext();

    @Nullable
    HttpAuthentication getAuthentication();

    List<RequestFilter> getRequestFilters();

    List<ResponseFilter> getResponseFilters();

    @Nullable
    @jakarta.annotation.Nullable
    String getFollowRedirects();

    @Nullable
    @jakarta.annotation.Nullable
    SSLParameters getSslParameters();

    @Value.Default
    default boolean isHttp11Only() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int getClientSpec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
