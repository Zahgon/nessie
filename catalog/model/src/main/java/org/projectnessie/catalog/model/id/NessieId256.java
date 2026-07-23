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
package org.projectnessie.catalog.model.id;

import java.nio.ByteBuffer;

final class NessieId256 implements NessieId {

    private static final char[] HEX = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    private final long l0;

    private final long l1;

    private final long l2;

    private final long l3;

    private NessieId256(long l0, long l1, long l2, long l3) {
        this.l0 = l0;
        this.l1 = l1;
        this.l2 = l2;
        this.l3 = l3;
    }

    static NessieId nessieIdFromByteAccessor(ByteAccessor byteAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long longFromByteAccessor(ByteAccessor byteAt, int offset) {
        long l = (((long) byteAt.get(offset++)) & 0xffL) << 56;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 48;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 40;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 32;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 24;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 16;
        l |= (((long) byteAt.get(offset++)) & 0xffL) << 8;
        l |= ((long) byteAt.get(offset)) & 0xffL;
        return l;
    }

    static NessieId nessieIdFromLongs(long l0, long l1, long l2, long l3) {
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

    private static byte byteFromLong(long v, int index) {
        return (byte) (v >> (56 - index * 8L));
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

    private static void idLongString(StringBuilder sb, long v) {
        sb.append(HEX[(int) ((v >> 60) & 15)]).append(HEX[(int) ((v >> 56) & 15)]).append(HEX[(int) ((v >> 52) & 15)]).append(HEX[(int) ((v >> 48) & 15)]).append(HEX[(int) ((v >> 44) & 15)]).append(HEX[(int) ((v >> 40) & 15)]).append(HEX[(int) ((v >> 36) & 15)]).append(HEX[(int) ((v >> 32) & 15)]).append(HEX[(int) ((v >> 28) & 15)]).append(HEX[(int) ((v >> 24) & 15)]).append(HEX[(int) ((v >> 20) & 15)]).append(HEX[(int) ((v >> 16) & 15)]).append(HEX[(int) ((v >> 12) & 15)]).append(HEX[(int) ((v >> 8) & 15)]).append(HEX[(int) ((v >> 4) & 15)]).append(HEX[(int) (v & 15)]);
    }

    @Override
    public byte[] idAsBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void idLongBytes(long v, byte[] b, int offset) {
        b[offset++] = (byte) ((v >> 56) & 0xff);
        b[offset++] = (byte) ((v >> 48) & 0xff);
        b[offset++] = (byte) ((v >> 40) & 0xff);
        b[offset++] = (byte) ((v >> 32) & 0xff);
        b[offset++] = (byte) ((v >> 24) & 0xff);
        b[offset++] = (byte) ((v >> 16) & 0xff);
        b[offset++] = (byte) ((v >> 8) & 0xff);
        b[offset] = (byte) (v & 0xff);
    }

    @Override
    public void hash(NessieIdHasher idHasher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
