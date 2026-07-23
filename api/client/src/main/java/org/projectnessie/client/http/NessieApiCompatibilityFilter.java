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

import com.fasterxml.jackson.databind.JsonNode;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NessieApiCompatibilityFilter implements RequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(NessieApiCompatibilityFilter.class);

    private static final String MIN_API_VERSION = "minSupportedApiVersion";

    private static final String MAX_API_VERSION = "maxSupportedApiVersion";

    private static final String ACTUAL_API_VERSION = "actualApiVersion";

    private final int clientApiVersion;

    private final AtomicBoolean checkDone = new AtomicBoolean(false);

    private HttpClient httpClient;

    NessieApiCompatibilityFilter(int clientApiVersion) {
        this.clientApiVersion = clientApiVersion;
    }

    void setHttpClient(HttpClient httpClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void filter(RequestContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void check(int clientApiVersion, HttpClient httpClient) throws NessieApiCompatibilityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
