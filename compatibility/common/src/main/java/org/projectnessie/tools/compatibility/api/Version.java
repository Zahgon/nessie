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
package org.projectnessie.tools.compatibility.api;

import java.util.Arrays;
import java.util.Objects;

/**
 * Value object representing a released nessie version or "virtual" versions {@value
 * #CURRENT_STRING} or {@value #NOT_CURRENT_STRING}.
 */
public class Version implements Comparable<Version> {

    public static final Version NEW_STORAGE_MODEL_WITH_COMPAT_TESTING = Version.parseVersion("0.55.0");

    public static final Version SPEC_VERSION_IN_CONFIG_V2 = Version.parseVersion("0.55.0");

    public static final Version SPEC_VERSION_IN_CONFIG_V2_SEMVER = Version.parseVersion("0.57.0");

    public static final Version SPEC_VERSION_IN_CONFIG_V2_GA = Version.parseVersion("0.59.0");

    public static final Version ACTUAL_VERSION_IN_CONFIG_V2 = Version.parseVersion("0.59.0");

    /**
     * See <a href="https://github.com/projectnessie/nessie/pull/6894">PR #6894</a>.
     */
    public static final Version MERGE_KEY_BEHAVIOR_FIX = Version.parseVersion("0.59.1");

    /**
     * See <a href="https://github.com/projectnessie/nessie/pull/7854">PR #7854</a>.
     */
    public static final Version NESSIE_URL_API_SUFFIX = Version.parseVersion("0.75.0");

    public static final String CURRENT_STRING = "current";

    public static final String NOT_CURRENT_STRING = "not-current";

    private final int[] tuple;

    /**
     * Useful to run an upgrade test only for the in-tree version, when used in
     * {@code @VersionCondition(minVersion = "current")}.
     */
    public static final Version CURRENT = new Version(new int[] { Integer.MAX_VALUE });

    /**
     * Useful to exclude the {@link #CURRENT} version using {@code @VersionCondition(maxVersion =
     * "not-current")}.
     */
    public static final Version NOT_CURRENT = new Version(new int[] { Integer.MAX_VALUE - 1 });

    private Version(int[] tuple) {
        this.tuple = tuple;
    }

    public static Version parseVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int parsePart(String part) {
        int val;
        try {
            val = Integer.parseInt(part);
            if (val < 0 || val >= Integer.MAX_VALUE - 1) {
                throw new NumberFormatException();
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid version number part: " + part);
        }
        return val;
    }

    public boolean isGreaterThan(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGreaterThanOrEqual(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLessThan(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLessThanOrEqual(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSame(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Version o) {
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
