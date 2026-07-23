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

import static com.google.common.hash.Hashing.hmacSha256;
import static java.nio.charset.StandardCharsets.UTF_8;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.hash.Hasher;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.projectnessie.catalog.service.objtypes.SignerKey;
import org.projectnessie.nessie.immutables.NessieImmutable;

@NessieImmutable
@JsonSerialize(as = ImmutableSignerSignature.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableSignerSignature.class)
@JsonDeserialize(as = ImmutableSignerSignature.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableSignerSignature.class)
public abstract class SignerSignature {

    public abstract String prefix();

    public abstract String identifier();

    public abstract String warehouseLocation();

    public abstract List<String> writeLocations();

    public abstract List<String> readLocations();

    public abstract long expirationTimestamp();

    @SuppressWarnings("UnstableApiUsage")
    public String sign(SignerKey signerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toPathParam(SignerKey signerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> verify(SignerKey signerKey, @NotNull String signature, @NotNull Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ImmutableSignerSignature.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
