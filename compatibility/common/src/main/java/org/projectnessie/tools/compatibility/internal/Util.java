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

import com.google.common.base.Throwables;
import java.net.URI;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ExtensionContext.Store;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.store.Namespace;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.tools.compatibility.api.Version;

final class Util {

    static final ExtensionContext.Namespace EXTENSION_CONTEXT_NAMESPACE = ExtensionContext.Namespace.create(Util.class);

    static final Namespace NAMESPACE = Namespace.create(EXTENSION_CONTEXT_NAMESPACE.getParts());

    private Util() {
    }

    static Store extensionStore(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RuntimeException throwUnchecked(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ExtensionContext classContext(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void forEachContextFromRoot(ExtensionContext current, Consumer<ExtensionContext> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> T withClassLoader(ClassLoader classLoader, Callable<T> callable) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static URI resolveNessieUri(URI base, Version version, Class<? extends NessieApi> apiType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
