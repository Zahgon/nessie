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
package org.projectnessie.catalog.files.adls;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Objects.requireNonNull;
import java.util.Optional;
import org.projectnessie.storage.uri.StorageUri;

public final class AdlsLocation {

    private final StorageUri uri;

    private final String storageAccount;

    private final String container;

    private final String authority;

    private final String path;

    private AdlsLocation(StorageUri uri, String authority, String storageAccount, String container, String path) {
        this.uri = uri;
        this.authority = authority;
        this.storageAccount = requireNonNull(storageAccount, "storageAccount argument missing");
        this.container = container;
        this.path = requireNonNull(path, "path argument missing, add a trailing '/' to the storage location");
    }

    public static AdlsLocation adlsLocation(StorageUri location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAdlsScheme(String scheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageUri getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String storageAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> container() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String authority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
