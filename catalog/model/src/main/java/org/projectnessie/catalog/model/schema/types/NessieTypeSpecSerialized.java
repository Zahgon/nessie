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
package org.projectnessie.catalog.model.schema.types;

import static java.util.Objects.requireNonNull;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import org.immutables.value.Value;
import org.projectnessie.catalog.model.schema.NessieField;
import org.projectnessie.catalog.model.schema.NessieStruct;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
@JsonSerialize(as = ImmutableNessieTypeSpecSerialized.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableNessieTypeSpecSerialized.class)
@JsonDeserialize(as = ImmutableNessieTypeSpecSerialized.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableNessieTypeSpecSerialized.class)
public interface NessieTypeSpecSerialized {

    String type();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - big-decimal (scale)
    // - fixed (length)
    Integer length();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - big-decimal
    // - time
    // - timestamp
    Integer precision();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - time
    // - timestamp
    Boolean withTimeZone();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - list
    // - map (value)
    NessieTypeSpecSerialized elementType();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - list
    // - map (value)
    Integer icebergElementFieldId();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - list
    // - map (value)
    Boolean elementsNullable();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - map
    NessieTypeSpecSerialized keyType();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    // Used for:
    // - map
    Integer icebergKeyFieldId();

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    // Used for:
    // - struct (fields)
    List<NessieField> fields();

    @Nullable
    @jakarta.annotation.Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    String icebergRecordName();

    static NessieTypeSpecSerialized wrap(NessieTypeSpec value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.NonAttribute
    default NessieTypeSpec unwrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
