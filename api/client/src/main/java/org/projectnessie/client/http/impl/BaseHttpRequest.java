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

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.projectnessie.client.http.impl.HttpUtils.GZIP;
import static org.projectnessie.client.http.impl.HttpUtils.GZIP_DEFLATE;
import static org.projectnessie.client.http.impl.HttpUtils.HEADER_ACCEPT;
import static org.projectnessie.client.http.impl.HttpUtils.HEADER_ACCEPT_ENCODING;
import static org.projectnessie.client.http.impl.HttpUtils.HEADER_CONTENT_ENCODING;
import static org.projectnessie.client.http.impl.HttpUtils.HEADER_CONTENT_TYPE;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import jakarta.annotation.Nullable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.zip.GZIPOutputStream;
import org.projectnessie.client.http.HttpAuthentication;
import org.projectnessie.client.http.HttpClient.Method;
import org.projectnessie.client.http.HttpClientException;
import org.projectnessie.client.http.HttpClientReadTimeoutException;
import org.projectnessie.client.http.HttpRequest;
import org.projectnessie.client.http.HttpResponse;
import org.projectnessie.client.http.RequestContext;
import org.projectnessie.client.http.ResponseContext;

public abstract class BaseHttpRequest extends HttpRequest {

    private static final TypeReference<Map<String, Object>> MAP_TYPE = new TypeReference<>() {
    };

    protected BaseHttpRequest(HttpRuntimeConfig config, URI baseUri) {
        super(config, baseUri);
    }

    @Override
    public HttpResponse executeRequest(Method method, Object body) throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepareRequest(RequestContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResponseContext processResponse(URI uri, Method method, Object body, RequestContext requestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract ResponseContext sendAndReceive(URI uri, Method method, Object body, RequestContext requestContext) throws IOException, InterruptedException;

    protected void processRequestFilters(RequestContext requestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processResponseFilters(ResponseContext responseContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RuntimeException processCallbacks(RequestContext requestContext, @Nullable ResponseContext responseContext, @Nullable RuntimeException originalError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void cleanUp(ResponseContext responseContext, RuntimeException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void writeToOutputStream(RequestContext context, OutputStream outputStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private OutputStream wrapOutputStream(OutputStream base) throws IOException {
        return config.isDisableCompression() ? base : new GZIPOutputStream(base);
    }

    private void writeBody(OutputStream out, Object body) throws IOException {
        Class<?> bodyType = body.getClass();
        if (bodyType != String.class) {
            ObjectWriter writer = config.getMapper().writer();
            if (config.getJsonView() != null) {
                writer = writer.withView(config.getJsonView());
            }
            writer.forType(bodyType).writeValue(out, body);
        } else {
            // This is mostly used for testing bad/broken JSON
            out.write(((String) body).getBytes(UTF_8));
        }
    }

    private void writeFormData(OutputStream out, Object body) throws IOException {
        ObjectMapper mapper = config.getMapper();
        Map<String, Object> map = mapper.convertValue(body, MAP_TYPE);
        boolean first = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() == null) {
                continue;
            }
            if (!first) {
                out.write('&');
            } else {
                first = false;
            }
            String key = URLEncoder.encode(entry.getKey(), UTF_8);
            String value = URLEncoder.encode(mapper.convertValue(entry.getValue(), String.class), UTF_8);
            out.write(key.getBytes(UTF_8));
            out.write('=');
            out.write(value.getBytes(UTF_8));
        }
    }
}
