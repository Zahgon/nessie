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
import static org.junit.jupiter.api.extension.ConditionEvaluationResult.enabled;
import static org.junit.platform.commons.support.AnnotationSupport.findAnnotation;
import static org.projectnessie.tools.compatibility.api.Version.parseVersion;
import static org.projectnessie.tools.compatibility.internal.AnnotatedFields.populateAnnotatedFields;
import java.lang.reflect.AnnotatedElement;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.platform.commons.util.AnnotationUtils;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.UniqueId.Segment;
import org.projectnessie.junit.engine.MultiEnvTestExtension;
import org.projectnessie.tools.compatibility.api.NessieVersion;
import org.projectnessie.tools.compatibility.api.Version;
import org.projectnessie.tools.compatibility.api.VersionCondition;

/**
 * Base class for all Nessie multi-version tests.
 *
 * <p>Implements extension to handle {@link VersionCondition}.
 */
abstract class AbstractMultiVersionExtension implements BeforeAllCallback, BeforeEachCallback, ExecutionCondition, MultiEnvTestExtension {

    private static final String NESSIE_VERSION_SEGMENT_TYPE = "nessie-version";

    private static final ConditionEvaluationResult PASS = enabled(null);

    @Override
    public String segmentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> allEnvironmentIds(ConfigurationParameters configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkExtensions(Class<?> testClass) {
        long count = multiVersionExtensionsForTestClass(Stream.of(testClass)).count();
        if (count > 1) {
            // Sanity check, it's illegal to have multiple nessie-compatibility extensions on one test
            // class
            throw new IllegalStateException(String.format("Test class %s contains more than one Nessie multi-version extension", testClass.getName()));
        }
    }

    @Override
    public ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isNessieMultiVersionTest(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static Stream<Class<? extends AbstractMultiVersionExtension>> multiVersionExtensionsForTestClass(Stream<Class<?>> classStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ConditionEvaluationResult conditionCheck(Version version, AnnotatedElement annotated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Version populateNessieVersionAnnotatedFields(ExtensionContext context, Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<Version> nessieVersionFromContext(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<Version> nessieVersionFromContext(UniqueId uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
