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

import static com.google.common.base.Preconditions.checkState;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;
import org.projectnessie.catalog.model.id.NessieIdHasher;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
@JsonSerialize(as = ImmutableNessieDecimalTypeSpec.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableNessieDecimalTypeSpec.class)
@JsonDeserialize(as = ImmutableNessieDecimalTypeSpec.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableNessieDecimalTypeSpec.class)
public interface NessieDecimalTypeSpec extends NessieTypeSpec {

    int scale();

    int precision();

    @Override
    default NessieType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void hash(NessieIdHasher idHasher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default StringBuilder asString(StringBuilder targetBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Check
    default void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
