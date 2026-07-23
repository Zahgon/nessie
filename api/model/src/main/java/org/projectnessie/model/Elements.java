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
package org.projectnessie.model;

import static java.lang.String.format;
import static org.projectnessie.model.ContentKey.MAX_ELEMENTS;
import static org.projectnessie.model.ContentKey.MAX_LENGTH;
import static org.projectnessie.model.Util.FIRST_ALLOWED_KEY_CHAR;
import java.util.List;

public interface Elements {

    List<String> getElements();

    String[] getElementsArray();

    int getElementCount();

    static List<String> elementsFromPathString(String encoded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toPathString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toPathStringEscaped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toCanonicalString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void validate(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
