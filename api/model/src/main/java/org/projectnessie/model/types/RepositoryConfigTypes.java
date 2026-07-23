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
package org.projectnessie.model.types;

import static java.util.Objects.requireNonNull;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import javax.annotation.Nonnull;
import org.projectnessie.model.RepositoryConfig;

/**
 * Provides the registry for all {@link RepositoryConfig repository config types}.
 *
 * <p>Repository config types are loaded via {@link RepositoryConfigTypeBundle}s using Java's {@link
 * ServiceLoader service loader} mechanism.
 */
public final class RepositoryConfigTypes {

    public static RepositoryConfig.Type[] all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @jakarta.annotation.Nonnull
    public static RepositoryConfig.Type forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class RegistryHelper implements RepositoryConfigTypeRegistry {

        private final List<RepositoryConfig.Type> list = new ArrayList<>();

        private final Map<String, RepositoryConfig.Type> names = new HashMap<>();

        @Override
        public void register(Class<? extends RepositoryConfig> type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void add(RepositoryConfig.Type unknownRepositoryConfigType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal class providing the actual registry. This is a separate class to implicitly use lazy
     * initialization.
     */
    private static final class Registry {

        private static final RepositoryConfig.Type[] all;

        private static final Map<String, RepositoryConfig.Type> byName;

        static {
            RegistryHelper registryHelper = new RegistryHelper();
            // Add the "DEFAULT" type.
            RepositoryConfig.Type unknownRepositoryConfigType = new DefaultRepositoryConfigTypeImpl();
            registryHelper.add(unknownRepositoryConfigType);
            for (RepositoryConfigTypeBundle bundle : ServiceLoader.load(RepositoryConfigTypeBundle.class)) {
                bundle.register(registryHelper);
            }
            byName = Collections.unmodifiableMap(registryHelper.names);
            all = registryHelper.list.toArray(new RepositoryConfig.Type[0]);
        }

        private static RepositoryConfig.Type[] all() {
            return all.clone();
        }

        private static RepositoryConfig.Type forName(String name) {
            RepositoryConfig.Type type = byName.get(name);
            if (type == null) {
                throw new IllegalArgumentException("No repository config type registered for name " + name);
            }
            return type;
        }
    }

    /**
     * Internally used wrapper for a {@link RepositoryConfig.Type}.
     */
    private static final class RepositoryConfigTypeImpl implements RepositoryConfig.Type {

        private final String name;

        private final Class<? extends RepositoryConfig> type;

        private RepositoryConfigTypeImpl(String name, Class<? extends RepositoryConfig> type) {
            this.name = name;
            this.type = type;
        }

        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends RepositoryConfig> type() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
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
    }

    /**
     * Internally used wrapper for the {@code UNKNOWN} repository config type.
     */
    private static final class DefaultRepositoryConfigTypeImpl implements RepositoryConfig.Type {

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends RepositoryConfig> type() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
