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

import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Represents an ID in the Nessie Catalog. Users of this class must not interpret the value/content
 * of the ID. Nessie Catalog IDs consist only of bytes.
 */
public final class NessieIdGeneric implements NessieId {

    private static final char[] HEX = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    private final byte[] id;

    private NessieIdGeneric(byte[] id) {
        this.id = id;
    }

    static NessieIdGeneric nessieIdFromBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieId nessieIdFromByteAccessor(int size, ByteAccessor byteAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte byteAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long longAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String idAsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StringBuilder idBytesString(StringBuilder sb) {
        for (byte b : id) {
            sb.append(HEX[(b >> 4) & 15]);
            sb.append(HEX[b & 15]);
        }
        return sb;
    }

    @Override
    public byte[] idAsBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
