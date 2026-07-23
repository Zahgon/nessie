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
package org.projectnessie.catalog.model.id;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Map.Entry.comparingByKey;
import com.google.common.hash.Hasher;
import com.google.common.hash.Hashing;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@SuppressWarnings("UnstableApiUsage")
final class IdHasherImpl implements NessieIdHasher {

    private final Hasher hashing;

    IdHasherImpl() {
        hashing = Hashing.sha256().newHasher();
    }

    @Override
    public NessieIdHasher hash(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("EnumOrdinal")
    public NessieIdHasher hash(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(ByteBuffer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hash(Hashable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hashCollection(Collection<? extends Hashable> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hashUuidCollection(Collection<UUID> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hashIntCollection(Collection<Integer> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hashLongCollection(Collection<Long> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieIdHasher hashStringToStringMap(Map<String, String> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieId generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
