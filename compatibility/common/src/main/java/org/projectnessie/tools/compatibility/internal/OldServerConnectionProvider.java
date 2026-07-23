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

import static org.projectnessie.tools.compatibility.internal.Configurations.backendConfigBuilderApply;
import static org.projectnessie.tools.compatibility.internal.Util.withClassLoader;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class OldServerConnectionProvider implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger(OldServerConnectionProvider.class);

    private final ServerKey serverKey;

    final AutoCloseable connectionProvider;

    OldServerConnectionProvider(ServerKey serverKey, ClassLoader classLoader, Consumer<Object> backendConfigConsumer) {
        try {
            this.serverKey = serverKey;
            LOGGER.info("Creating connection provider for Nessie version {} with {} using {}", serverKey.getVersion(), serverKey.getStorageName(), serverKey.getConfig());
            this.connectionProvider = createBackend(classLoader, serverKey, backendConfigConsumer);
        } catch (Exception e) {
            throw Util.throwUnchecked(e);
        }
    }

    static AutoCloseable createBackend(ClassLoader classLoader, ServerKey serverKey, Consumer<Object> backendConfigConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
