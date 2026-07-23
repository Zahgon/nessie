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
package org.projectnessie.client.http;

import static org.projectnessie.client.NessieConfigConstants.CONF_ENABLE_API_COMPATIBILITY_CHECK;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.net.URI;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import org.projectnessie.client.NessieClientBuilder;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.client.auth.NessieAuthentication;
import org.projectnessie.client.rest.v1.HttpApiV1;
import org.projectnessie.client.rest.v1.RestV1Client;
import org.projectnessie.client.rest.v2.HttpApiV2;
import org.projectnessie.model.ser.Views;

/**
 * {@link NessieHttpClientBuilder} and {@link NessieClientBuilder} implementation for HTTP/REST.
 */
public class NessieHttpClientBuilderImpl extends NessieHttpClientBuilder.AbstractNessieHttpClientBuilder {

    private static final ObjectMapper MAPPER = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT).disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);

    private final HttpClient.Builder builder = HttpClient.builder().setObjectMapper(MAPPER);

    private boolean tracing;

    private boolean enableApiCompatibilityCheck = Boolean.parseBoolean(System.getProperty(CONF_ENABLE_API_COMPATIBILITY_CHECK, "true"));

    public NessieHttpClientBuilderImpl() {
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> names() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int priority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @CanIgnoreReturnValue
    public NessieHttpClientBuilderImpl withUri(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @CanIgnoreReturnValue
    public NessieHttpClientBuilderImpl withAuthentication(NessieAuthentication authentication) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withTracing(boolean tracing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withReadTimeout(int readTimeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withConnectionTimeout(int connectionTimeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withDisableCompression(boolean disableCompression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withSSLCertificateVerificationDisabled(boolean certificateVerificationDisabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withSSLContext(SSLContext sslContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withSSLParameters(SSLParameters sslParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withHttp2Upgrade(boolean http2Upgrade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withFollowRedirects(String redirects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @CanIgnoreReturnValue
    @Override
    @Deprecated
    public NessieHttpClientBuilderImpl withForceUrlConnectionClient(boolean forceUrlConnectionClient) {
        builder.setForceUrlConnectionClient(forceUrlConnectionClient);
        return this;
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withClientName(String clientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withApiCompatibilityCheck(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl withResponseFactory(HttpResponseFactory responseFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl addRequestFilter(RequestFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public NessieHttpClientBuilderImpl addResponseFilter(ResponseFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieHttpClientBuilderImpl fromConfig(Function<String, String> configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieHttpClientBuilderImpl withAuthenticationFromConfig(Function<String, String> configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieHttpClientBuilderImpl withUri(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieHttpClientBuilder withHttpHeader(String header, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieClientBuilder withCancellationFuture(CompletionStage<?> cancellationFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <API extends NessieApi> API build(Class<API> apiVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
