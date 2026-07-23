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
package org.projectnessie.catalog.service.rest;

import static java.lang.String.format;
import static java.net.URLEncoder.encode;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.projectnessie.api.v2.params.ReferenceResolver.resolveReferencePathElement;
import static org.projectnessie.model.Validation.REF_NAME_PATH_ELEMENT_REGEX;
import java.net.URI;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.Reference;

public interface ExternalBaseUri {

    URI externalBaseURI();

    default URI coreRootURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default URI catalogBaseURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default URI icebergBaseURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isNessieCatalogUri(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Pattern SNAPSHOT_URI_PATTERN = Pattern.compile(".*/trees/" + REF_NAME_PATH_ELEMENT_REGEX + "/snapshot/(.*)$");

    default Optional<TableRef> resolveTableFromUri(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParsedReference parseRefPathString(String refPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void icebergConfigDefaults(BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void icebergConfigOverrides(BiConsumer<String, String> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String icebergS3SignerPathWithPath(String prefix, String signerParam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
