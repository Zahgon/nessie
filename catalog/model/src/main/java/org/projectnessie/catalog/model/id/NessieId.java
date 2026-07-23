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

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Represents an ID in the Nessie Catalog. Users of this class must not interpret the value/content
 * of the ID. Nessie Catalog IDs consist only of bytes.
 */
@JsonSerialize(using = NessieIdSerializer.class)
@tools.jackson.databind.annotation.JsonSerialize(using = NessieIdSerializer3.class)
@JsonDeserialize(using = NessieIdDeserializer.class)
@tools.jackson.databind.annotation.JsonDeserialize(using = NessieIdDeserializer3.class)
public interface NessieId extends Hashable {

    static NessieId randomNessieId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId nessieIdFromBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId emptyNessieId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId nessieIdFromByteAccessor(int size, ByteAccessor byteAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId nessieIdFromLongs(long l0, long l1, long l2, long l3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId transientNessieId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Size in bytes.
     */
    int size();

    byte byteAt(int index);

    long longAt(int index);

    ByteBuffer id();

    String idAsString();

    byte[] idAsBytes();

    @Override
    default void hash(NessieIdHasher idHasher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface ByteAccessor {

        byte get(int index);
    }
}
