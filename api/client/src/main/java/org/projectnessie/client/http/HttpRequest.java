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

import static java.util.Objects.requireNonNull;
import static org.projectnessie.client.http.impl.HttpUtils.checkArgument;
import static org.projectnessie.client.http.impl.HttpUtils.isHttpUri;
import java.net.URI;
import org.projectnessie.client.http.HttpClient.Method;
import org.projectnessie.client.http.impl.HttpHeaders;
import org.projectnessie.client.http.impl.HttpRuntimeConfig;
import org.projectnessie.client.http.impl.UriBuilder;

/**
 * Class to hold an ongoing HTTP request and its parameters/filters.
 */
public abstract class HttpRequest implements ExecutableHttpRequest<HttpClientException, RuntimeException> {

    protected final HttpRuntimeConfig config;

    protected final UriBuilder uriBuilder;

    protected final HttpHeaders headers = new HttpHeaders();

    protected String contentsType = "application/json; charset=utf-8";

    protected String accept = "application/json; charset=utf-8";

    protected HttpAuthentication auth;

    protected boolean bypassFilters;

    protected HttpRequest(HttpRuntimeConfig config, URI baseUri) {
        requireNonNull(baseUri, "Base URI cannot be null");
        checkArgument(isHttpUri(baseUri), "Base URI must be a valid http or https address: %s", baseUri);
        this.uriBuilder = new UriBuilder(baseUri);
        this.config = config;
        int clientSpec = config.getClientSpec();
        if (clientSpec > 0) {
            headers.put("Nessie-Client-Spec", Integer.toString(clientSpec));
        }
    }

    public HttpRequest authentication(HttpAuthentication auth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest contentsType(String contentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest accept(String accept) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest path(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest queryParam(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest queryParam(String name, Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest header(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    HttpRequest bypassFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract HttpResponse executeRequest(Method method, Object body) throws HttpClientException;

    @Override
    public HttpResponse get() throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpResponse delete() throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpResponse post(Object obj) throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpResponse put(Object obj) throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpResponse postForm(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpRequest resolveTemplate(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <E extends Exception> ExecutableHttpRequest<E, RuntimeException> unwrap(Class<E> ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <E1 extends Exception, E2 extends Exception> ExecutableHttpRequest<E1, E2> unwrap(Class<E1> ex1, Class<E2> ex2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
