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
import org.projectnessie.model.Content;

/**
 * Provides the registry for all {@link Content content types}.
 *
 * <p>Content types are loaded via {@link ContentTypeBundle}s using Java's {@link ServiceLoader
 * service loader} mechanism.
 */
public final class ContentTypes {

    public static Content.Type[] all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @jakarta.annotation.Nonnull
    public static Content.Type forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class RegistryHelper implements ContentTypeRegistry {

        private final List<Content.Type> list = new ArrayList<>();

        private final Map<String, Content.Type> names = new HashMap<>();

        @Override
        public void register(Class<? extends Content> type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void add(Content.Type unknownContentType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal class providing the actual registry. This is a separate class to implicitly use lazy
     * initialization.
     */
    private static final class Registry {

        private static final Content.Type[] all;

        private static final Map<String, Content.Type> byName;

        static {
            RegistryHelper registryHelper = new RegistryHelper();
            // Add the "DEFAULT" type.
            Content.Type unknownContentType = new DefaultContentTypeImpl();
            registryHelper.add(unknownContentType);
            for (ContentTypeBundle bundle : ServiceLoader.load(ContentTypeBundle.class)) {
                bundle.register(registryHelper);
            }
            byName = Collections.unmodifiableMap(registryHelper.names);
            all = registryHelper.list.toArray(new Content.Type[0]);
        }

        private static Content.Type[] all() {
            return all.clone();
        }

        private static Content.Type forName(String name) {
            Content.Type type = byName.get(name);
            if (type == null) {
                throw new IllegalArgumentException("No content type registered for name " + name);
            }
            return type;
        }
    }

    /**
     * Internally used wrapper for a {@link Content.Type}.
     */
    private static final class ContentTypeImpl implements Content.Type {

        private final String name;

        private final Class<? extends Content> type;

        private ContentTypeImpl(String name, Class<? extends Content> type) {
            this.name = name;
            this.type = type;
        }

        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends Content> type() {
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
     * Internally used wrapper for the {@code UNKNOWN} content type.
     */
    private static final class DefaultContentTypeImpl implements Content.Type {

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
        public Class<? extends Content> type() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
