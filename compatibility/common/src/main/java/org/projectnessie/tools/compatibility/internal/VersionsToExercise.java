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

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Arrays;
import java.util.Objects;
import java.util.Properties;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.platform.engine.ConfigurationParameters;
import org.projectnessie.tools.compatibility.api.Version;

final class VersionsToExercise {

    public static final String NESSIE_VERSIONS_PROPERTY = "nessie.versions";

    private VersionsToExercise() {
    }

    static SortedSet<Version> versionsFromValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String valueFromResource(String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SortedSet<Version> versionsForEngine(ConfigurationParameters configuration, String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SortedSet<Version> versionsForEngine(ConfigurationParameters configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
