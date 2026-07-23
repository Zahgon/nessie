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
import static java.util.Objects.requireNonNull;
import java.net.URI;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.projectnessie.client.http.HttpClientException;

/**
 * Construct a URI from base and paths. Adds query parameters, supports templates and handles url
 * encoding of path.
 */
public class UriBuilder {

    private static final Pattern BACKSLASH_PATTERN = Pattern.compile("\\+");

    private final URI baseUri;

    private final StringBuilder uri = new StringBuilder();

    private final StringBuilder query = new StringBuilder();

    private final Map<String, String> templateValues = new HashMap<>();

    public UriBuilder(URI baseUri) {
        this.baseUri = requireNonNull(baseUri, "baseUri is null");
    }

    public UriBuilder path(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UriBuilder queryParam(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UriBuilder resolveTemplate(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void checkEmpty(Map<String, String> templates, StringBuilder uri) {
        if (!templates.isEmpty()) {
            String keys = String.join(";", templates.keySet());
            throw new HttpClientException(String.format("Cannot build uri. Not all template keys (%s) were used in uri %s", keys, uri));
        }
    }

    public URI build() throws HttpClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String encode(String s) throws HttpClientException {
        // URLEncoder encodes space ' ' to + according to how encoding forms should work. When
        // encoding URLs %20 should be used instead.
        return BACKSLASH_PATTERN.matcher(URLEncoder.encode(s, UTF_8)).replaceAll("%20");
    }
}
