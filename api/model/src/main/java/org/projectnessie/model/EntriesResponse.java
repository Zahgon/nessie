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
package org.projectnessie.model;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.List;
import javax.annotation.Nullable;
import javax.validation.constraints.NotNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.immutables.value.Value;
import org.projectnessie.model.ser.Views;

@Value.Immutable
@JsonSerialize(as = ImmutableEntriesResponse.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableEntriesResponse.class)
@JsonDeserialize(as = ImmutableEntriesResponse.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableEntriesResponse.class)
public interface EntriesResponse extends PaginatedResponse {

    static ImmutableEntriesResponse.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @jakarta.validation.constraints.NotNull
    List<Entry> getEntries();

    /**
     * The effective reference (for example a branch or tag) including the commit ID from which the
     * entries were fetched. Never null when using REST API v2.
     */
    // Only nullable in V1
    @Nullable
    @jakarta.annotation.Nullable
    @JsonView(Views.V2.class)
    Reference getEffectiveReference();

    @Value.Immutable
    @JsonSerialize(as = ImmutableEntry.class)
    @tools.jackson.databind.annotation.JsonSerialize(as = ImmutableEntry.class)
    @JsonDeserialize(as = ImmutableEntry.class)
    @tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableEntry.class)
    interface Entry {

        static ImmutableEntry.Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        @jakarta.validation.constraints.NotNull
        @Value.Parameter(order = 2)
        // workaround self-referencing 'ref'
        @Schema(ref = "#/components/schemas/Type")
        Content.Type getType();

        @NotNull
        @jakarta.validation.constraints.NotNull
        @Value.Parameter(order = 1)
        ContentKey getName();

        @JsonView(Views.V2.class)
        @Value.Parameter(order = 3)
        @Nullable
        // for V1 backwards compatibility
        @jakarta.annotation.Nullable
        String getContentId();

        @JsonView(Views.V2.class)
        @Value.Parameter(order = 4)
        @Nullable
        // for V1 backwards compatibility
        @jakarta.annotation.Nullable
        @tools.jackson.databind.annotation.JsonTypeIdResolver(org.projectnessie.model.types.Jackson3ContentTypeIdResolver.class)
        Content getContent();

        @Value.Check
        default void verify() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Entry entry(ContentKey name, Content.Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Entry entry(ContentKey name, Content.Type type, String contentId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Entry entry(ContentKey name, Content.Type type, Content content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
