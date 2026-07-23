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
package org.projectnessie.versioned;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.immutables.value.Value;
import org.projectnessie.model.ContentKey;

/**
 * Additional information related to the incoming API request.
 */
@Value.Immutable
@Value.Style(allParameters = true)
public interface RequestMeta {

    /**
     * Indicates whether access checks shall be performed for a write/update request.
     */
    boolean forWrite();

    @Value.Default
    default Map<ContentKey, Set<String>> keyActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Set<String> keyActions(ContentKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RequestMetaBuilder apiWrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RequestMetaBuilder apiRead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RequestMeta API_WRITE = apiWrite().build();

    RequestMeta API_READ = apiRead().build();

    final class RequestMetaBuilder {

        private final Map<ContentKey, Set<String>> keyActions = new HashMap<>();

        private boolean forWrite;

        public RequestMetaBuilder forWrite(boolean forWrite) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RequestMetaBuilder addKeyAction(ContentKey key, String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RequestMetaBuilder addKeyActions(ContentKey key, Set<String> names) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RequestMetaBuilder newBuilder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RequestMeta build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
