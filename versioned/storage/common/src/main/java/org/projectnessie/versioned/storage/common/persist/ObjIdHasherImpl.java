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
package org.projectnessie.versioned.storage.common.persist;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Map.Entry.comparingByKey;
import com.google.common.hash.Hasher;
import com.google.common.hash.Hashing;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@SuppressWarnings("UnstableApiUsage")
final class ObjIdHasherImpl implements ObjIdHasher {

    private final Hasher hasher;

    ObjIdHasherImpl(Hasher hasher) {
        this.hasher = hasher;
    }

    ObjIdHasherImpl() {
        this(Hashing.sha256().newHasher());
    }

    @Override
    public ObjIdHasher hash(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(ByteBuffer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(ObjId value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hash(Hashable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hashCollection(Collection<? extends Hashable> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hashUuidCollection(Collection<UUID> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hashIntCollection(Collection<Integer> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hashLongCollection(Collection<Long> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjIdHasher hashStringToStringMap(Map<String, String> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjId generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
