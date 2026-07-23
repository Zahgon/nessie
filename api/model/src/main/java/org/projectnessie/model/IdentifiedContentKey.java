/*
 * Copyright (C) 2023 Dremio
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

import static org.projectnessie.model.IdentifiedContentKey.IdentifiedElement.identifiedElement;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableIdentifiedContentKey.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableIdentifiedContentKey.class)
@JsonDeserialize(as = ImmutableIdentifiedContentKey.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableIdentifiedContentKey.class)
public interface IdentifiedContentKey {

    @NotNull
    @jakarta.validation.constraints.NotNull
    @Size
    @jakarta.validation.constraints.Size(min = 1)
    List<IdentifiedElement> elements();

    @NotNull
    @jakarta.validation.constraints.NotNull
    ContentKey contentKey();

    @JsonIgnore
    @Value.Redacted
    default IdentifiedElement lastElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    Content.Type type();

    @Value.Check
    default void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Immutable
    @JsonSerialize(as = ImmutableIdentifiedElement.class)
    @tools.jackson.databind.annotation.JsonSerialize(as = ImmutableIdentifiedElement.class)
    @JsonDeserialize(as = ImmutableIdentifiedElement.class)
    @tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableIdentifiedElement.class)
    interface IdentifiedElement {

        @Value.Parameter(order = 1)
        String element();

        @Value.Parameter(order = 2)
        @Nullable
        @jakarta.annotation.Nullable
        String contentId();

        static IdentifiedElement identifiedElement(String element, String contentId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static ImmutableIdentifiedContentKey.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IdentifiedContentKey identifiedContentKeyFromContent(ContentKey key, Content content, Function<List<String>, String> keyToContentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IdentifiedContentKey identifiedContentKeyFromContent(ContentKey key, Content.Type type, String contentId, Function<List<String>, String> keyToContentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
