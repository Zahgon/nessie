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
package org.projectnessie.versioned.storage.common.objtypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

final class CommitHeadersImpl implements CommitHeaders {

    private final Map<String, List<String>> map;

    private CommitHeadersImpl(Map<String, List<String>> map) {
        this.map = map;
    }

    static CommitHeaders.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class BuilderImpl implements CommitHeaders.Builder {

        private final Map<String, List<String>> map;

        public BuilderImpl(Map<String, List<String>> map) {
            this.map = map;
        }

        @Override
        public CommitHeaders.Builder add(String name, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CommitHeaders.Builder from(CommitHeaders headers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private List<String> nameList(String name) {
            return map.computeIfAbsent(lowerCase(name), x -> new ArrayList<>());
        }

        @Override
        public CommitHeaders build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public String getFirst(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getAll(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String lowerCase(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
