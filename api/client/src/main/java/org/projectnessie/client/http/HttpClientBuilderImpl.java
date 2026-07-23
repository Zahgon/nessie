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
package org.projectnessie.client.http;

import static java.util.Locale.ROOT;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_SSL_NO_CERTIFICATE_VERIFICATION;
import static org.projectnessie.client.http.impl.HttpUtils.checkArgument;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.net.Socket;
import java.net.URI;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;
import org.projectnessie.client.NessieConfigConstants;
import org.projectnessie.client.http.impl.HttpClientFactory;
import org.projectnessie.client.http.impl.HttpRuntimeConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class HttpClientBuilderImpl implements HttpClient.Builder {

    private static final Logger LOGGER = LoggerFactory.getLogger(HttpClientBuilderImpl.class);

    private URI baseUri;

    private ObjectMapper mapper;

    private Class<?> jsonView;

    private HttpResponseFactory responseFactory = HttpResponse::new;

    private boolean sslNoCertificateVerification;

    private SSLContext sslContext;

    private SSLParameters sslParameters;

    private HttpAuthentication authentication;

    private int readTimeoutMillis = Integer.getInteger("sun.net.client.defaultReadTimeout", NessieConfigConstants.DEFAULT_READ_TIMEOUT_MILLIS);

    private int connectionTimeoutMillis = Integer.getInteger("sun.net.client.defaultConnectionTimeout", NessieConfigConstants.DEFAULT_CONNECT_TIMEOUT_MILLIS);

    private boolean disableCompression;

    private final List<RequestFilter> requestFilters = new ArrayList<>();

    private final List<ResponseFilter> responseFilters = new ArrayList<>();

    private boolean http2Upgrade;

    private String followRedirects;

    private boolean forceUrlConnectionClient;

    private String httpClientName;

    private int clientSpec = 2;

    private CompletionStage<?> cancellationFuture;

    private final Map<String, List<String>> customHeaders = new HashMap<>();

    HttpClientBuilderImpl() {
    }

    HttpClientBuilderImpl(HttpClientBuilderImpl other) {
        this.baseUri = other.baseUri;
        this.mapper = other.mapper == null ? null : other.mapper.copy();
        this.jsonView = other.jsonView;
        this.responseFactory = other.responseFactory;
        this.sslNoCertificateVerification = other.sslNoCertificateVerification;
        this.sslContext = other.sslContext;
        this.sslParameters = other.sslParameters;
        this.authentication = other.authentication == null ? null : other.authentication.copy();
        this.readTimeoutMillis = other.readTimeoutMillis;
        this.connectionTimeoutMillis = other.connectionTimeoutMillis;
        this.disableCompression = other.disableCompression;
        this.requestFilters.addAll(other.requestFilters);
        this.responseFilters.addAll(other.responseFilters);
        this.http2Upgrade = other.http2Upgrade;
        this.followRedirects = other.followRedirects;
        this.forceUrlConnectionClient = other.forceUrlConnectionClient;
        this.httpClientName = other.httpClientName;
        this.clientSpec = other.clientSpec;
        this.cancellationFuture = other.cancellationFuture;
    }

    @CanIgnoreReturnValue
    @Override
    public HttpClient.Builder setClientSpec(int clientSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setBaseUri(URI baseUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setDisableCompression(boolean disableCompression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setObjectMapper(ObjectMapper mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setJsonView(Class<?> jsonView) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setResponseFactory(HttpResponseFactory responseFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setSslNoCertificateVerification(boolean noCertificateVerification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setSslContext(SSLContext sslContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setSslParameters(SSLParameters sslParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setAuthentication(HttpAuthentication authentication) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setHttp2Upgrade(boolean http2Upgrade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setFollowRedirects(String followRedirects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public HttpClient.Builder setForceUrlConnectionClient(boolean forceUrlConnectionClient) {
        this.forceUrlConnectionClient = forceUrlConnectionClient;
        return this;
    }

    @Override
    public HttpClient.Builder setHttpClientName(String httpClientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setReadTimeoutMillis(int readTimeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setConnectionTimeoutMillis(int connectionTimeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder addRequestFilter(RequestFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder addResponseFilter(ResponseFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    public HttpClient.Builder clearRequestFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    public HttpClient.Builder clearResponseFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    public HttpClient.Builder addTracing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder setCancellationFuture(CompletionStage<?> cancellationFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient.Builder addCustomHeader(String header, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpClient build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Set<String> clientNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ImplSwitch {

        static final Map<String, HttpClientFactory> IMPLEMENTATIONS;

        static final HttpClientFactory PREFERRED;

        static {
            IMPLEMENTATIONS = new HashMap<>();
            HttpClientFactory preferred = null;
            for (HttpClientFactory s : ServiceLoader.load(HttpClientFactory.class)) {
                if (s.available()) {
                    if (preferred == null || preferred.priority() > s.priority()) {
                        preferred = s;
                    }
                    IMPLEMENTATIONS.put(s.name().toLowerCase(ROOT), s);
                }
            }
            PREFERRED = preferred;
        }
    }
}
