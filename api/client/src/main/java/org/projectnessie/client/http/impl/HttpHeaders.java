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

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public final class HttpHeaders {

    private final Map<String, HttpHeader> headers = new LinkedHashMap<>();

    public void put(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<String> getValues(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getFirstValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Iterable<String>> asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<HttpHeader> allHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class HttpHeader {

        final String name;

        final Set<String> values = new LinkedHashSet<>();

        HttpHeader(String name) {
            this.name = name;
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addValue(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Iterable<String> getValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
