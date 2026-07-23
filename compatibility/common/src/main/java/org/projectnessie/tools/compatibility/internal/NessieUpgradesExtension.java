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

import static org.junit.jupiter.api.extension.ConditionEvaluationResult.disabled;
import static org.projectnessie.tools.compatibility.internal.AbstractNessieApiHolder.apiInstanceForField;
import static org.projectnessie.tools.compatibility.internal.AnnotatedFields.populateNessieApiFields;
import static org.projectnessie.tools.compatibility.internal.GlobalForClass.globalForClass;
import static org.projectnessie.tools.compatibility.internal.NessieServer.nessieServer;
import static org.projectnessie.tools.compatibility.internal.NessieServer.nessieServerExisting;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.projectnessie.tools.compatibility.api.TargetVersion;
import org.projectnessie.tools.compatibility.api.Version;

/**
 * Populates the {@link org.projectnessie.client.api.NessieApi} type fields in test classes and
 * starts a Nessie server (in-tree version), when needed.
 *
 * <p>Instances of {@link org.projectnessie.client.api.NessieApi} look like in-tree versions to the
 * tests, but are using the old Nessie version client code. Method calls are translated using Java
 * proxies, model classes are re-serialized.
 */
public class NessieUpgradesExtension extends AbstractMultiVersionExtension {

    @Override
    public ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeAll(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ServerKey buildServerKey(Version version, ExtensionContext context) {
        Path tempDir = globalForClass(context).getOrCompute("temporary-directory", x -> new TemporaryDirectory(), TemporaryDirectory.class).getPath();
        // Eagerly create the Nessie server instance
        Map<String, String> configuration = Collections.singletonMap("nessie.store.database.path", tempDir.resolve("persist").toString());
        return ServerKey.forContext(context, version, "RocksDB", configuration);
    }

    private BooleanSupplier initializeRepositorySupplier(ExtensionContext context, ServerKey serverKey) {
        return () -> globalForClass(context).getOrCompute("initialize-repository-" + serverKey.getStorageName(), k -> new AtomicBoolean(true), AtomicBoolean.class).getAndSet(false);
    }

    private void populateFields(ExtensionContext context, Object instance, Version version, Function<ExtensionContext, NessieServer> nessieServerSupplier) {
        populateNessieApiFields(context, instance, TargetVersion.TESTED, field -> apiInstanceForField(context, field, version, nessieServerSupplier));
    }
}
