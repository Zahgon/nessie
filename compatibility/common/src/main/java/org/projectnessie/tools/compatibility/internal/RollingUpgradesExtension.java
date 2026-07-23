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

import static org.projectnessie.tools.compatibility.internal.AbstractNessieApiHolder.apiInstanceForField;
import static org.projectnessie.tools.compatibility.internal.GlobalForClass.globalForClass;
import static org.projectnessie.tools.compatibility.internal.NessieServer.nessieServer;
import static org.projectnessie.tools.compatibility.internal.NessieServer.nessieServerExisting;
import static org.projectnessie.tools.compatibility.internal.Util.extensionStore;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.projectnessie.tools.compatibility.api.TargetVersion;
import org.projectnessie.tools.compatibility.api.Version;
import org.projectnessie.versioned.storage.mongodbtests.MongoDBBackendTestFactory;

/**
 * Simulates a rolling-upgrade situation with one Nessie instance running an old version and another
 * instance running the current (in-tree) version.
 *
 * <ul>
 *   <li>{@link org.projectnessie.tools.compatibility.api.NessieVersion} annotated fields get the
 *       old version injected.
 *   <li>{@link org.projectnessie.tools.compatibility.api.NessieAPI} annotated fields with {@code
 *       versionType} set to {@link TargetVersion#TESTED} get the API instance to the old version
 *       injected.
 *   <li>{@link org.projectnessie.tools.compatibility.api.NessieAPI} annotated fields with {@code
 *       versionType} set to {@link TargetVersion#CURRENT} get the API instance to the current
 *       (in-tree) version injected.
 * </ul>
 *
 * <p>The repository is re-initialized for every Nessie version combination.
 */
public class RollingUpgradesExtension extends AbstractMultiVersionExtension {

    @Override
    public void beforeAll(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ServerKey buildServerKey(Version version, ExtensionContext context) {
        MongoHolder mongo = getMongoHolder(context);
        // Eagerly create the Nessie server instance
        Map<String, String> configuration = mongo.mongo.getQuarkusConfig();
        return ServerKey.forContext(context, version, "MongoDB", configuration);
    }

    private static MongoHolder getMongoHolder(ExtensionContext context) {
        return globalForClass(context).getOrCompute("local-mongo", x -> new MongoHolder(), MongoHolder.class);
    }

    private void populateNessieApiFields(ExtensionContext context, Object instance, Version version, TargetVersion targetVersion, Function<ExtensionContext, NessieServer> nessieServerSupplier) {
        AnnotatedFields.populateNessieApiFields(context, instance, targetVersion, field -> apiInstanceForField(context, field, version, nessieServerSupplier));
    }

    static class MongoHolder implements AutoCloseable {

        final MongoDBBackendTestFactory mongo = new MongoDBBackendTestFactory();

        boolean started;

        synchronized void start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
