/*
 * Copyright (C) 2020 Dremio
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
package org.projectnessie.api.params;

import javax.annotation.Nullable;

/**
 * Legacy {@code FetchOption} enum. Use {@link org.projectnessie.model.FetchOption} instead.
 */
@Deprecated
public enum FetchOption {

    MINIMAL, ALL;

    public static boolean isFetchAll(@Nullable @jakarta.annotation.Nullable FetchOption fetchOption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getFetchOptionName(@Nullable @jakarta.annotation.Nullable FetchOption fetchOption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public org.projectnessie.model.FetchOption toModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
