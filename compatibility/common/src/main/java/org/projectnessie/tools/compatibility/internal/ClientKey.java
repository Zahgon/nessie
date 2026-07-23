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
package org.projectnessie.tools.compatibility.internal;

import static java.util.Objects.requireNonNull;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.tools.compatibility.api.Version;

/**
 * Value object representing the version, type and configuration of a {@link NessieApi}.
 */
final class ClientKey {

    private final Version version;

    private final String builderClass;

    private final Class<? extends NessieApi> type;

    private final Map<String, String> configs;

    ClientKey(Version version, String builderClass, Class<? extends NessieApi> type, Map<String, String> configs) {
        this.version = requireNonNull(version, "version");
        this.builderClass = requireNonNull(builderClass, "builderClass");
        this.type = requireNonNull(type, "type");
        this.configs = requireNonNull(configs, "configs");
    }

    Version getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getBuilderClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Class<? extends NessieApi> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, String> getConfigs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
