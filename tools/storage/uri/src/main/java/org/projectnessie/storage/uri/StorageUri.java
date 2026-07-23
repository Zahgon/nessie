/*
 * Copyright (C) 2024 Dremio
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
package org.projectnessie.storage.uri;

import com.google.common.base.Preconditions;
import java.net.URI;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * A utility class for working with file storage locations to be used instead of {@link URI} since
 * many actual object store locations do not always match the URI syntax.
 */
public class StorageUri implements Comparable<StorageUri> {

    public static final String SCHEME_FILE = "file";

    public static final Comparator<StorageUri> COMPARATOR = Comparator.<StorageUri, String>comparing(u -> normalizedForCompare(u.scheme)).thenComparing(u -> normalizedForCompare(u.authority)).thenComparing(u -> normalizedForCompare(u.path));

    private final String scheme;

    private final String authority;

    private final String path;

    private StorageUri(String location) {
        // `file:` URIs may come in different forms that are considered equivalent by java.net.URI
        // Convert to the form used by File.toURI().toString()
        this.scheme = scheme(location);
        if (scheme != null) {
            String schemeSpecific = location.substring(scheme.length() + 1);
            if (schemeSpecific.startsWith("//")) {
                int pathPos = schemeSpecific.indexOf('/', 2);
                if (pathPos < 0) {
                    this.authority = emptyToNull(schemeSpecific.substring(2));
                    this.path = null;
                } else {
                    this.authority = emptyToNull(schemeSpecific.substring(2, pathPos));
                    this.path = normalizedPath(schemeSpecific.substring(pathPos));
                }
            } else {
                this.authority = null;
                this.path = normalizedPath(schemeSpecific);
            }
        } else {
            this.authority = null;
            this.path = normalizedPath(location);
        }
    }

    private StorageUri(String scheme, String authority, String path) {
        this.scheme = scheme;
        this.authority = authority;
        this.path = path;
    }

    public String location() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StorageUri of(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StorageUri of(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static String scheme(String location) {
        int schemePos = location.indexOf(':');
        if (schemePos > 0) {
            return location.substring(0, schemePos).toLowerCase(Locale.ROOT);
        }
        return null;
    }

    @Nullable
    public String scheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String authority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String requiredAuthority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String requiredPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String pathWithoutLeadingTrailingSlash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAbsolute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageUri withTrailingSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(@Nonnull StorageUri other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String normalizedForCompare(String value) {
        return value == null ? "" : value;
    }

    private static String emptyToNull(String value) {
        return (value == null || value.isEmpty()) ? null : value;
    }

    private static String normalizedPath(String loc) {
        StringBuilder norm = new StringBuilder(loc.length());
        for (int pos = 0; pos < loc.length(); ) {
            int idx = loc.indexOf('/', pos);
            if (idx < 0) {
                idx = loc.length();
            } else {
                // skip the '/'
                idx++;
            }
            norm.append(loc, pos, idx);
            // drop excessive path separators
            while (idx < loc.length() && loc.charAt(idx) == '/') {
                idx++;
            }
            pos = idx;
        }
        return norm.toString();
    }

    public StorageUri relativize(StorageUri child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageUri relativize(String subLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageUri resolve(StorageUri rel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageUri resolve(String subPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
