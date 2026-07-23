/*
 * Copyright (C) 2022 Dremio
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

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations.unsafeWrap;
import static org.projectnessie.versioned.storage.common.persist.ObjIdHasher.objIdHasher;
import static org.projectnessie.versioned.storage.common.util.Hex.byteFromLong;
import static org.projectnessie.versioned.storage.common.util.Hex.hexChar;
import static org.projectnessie.versioned.storage.common.util.Hex.nibble;
import static org.projectnessie.versioned.storage.common.util.Hex.nibbleFromLong;
import static org.projectnessie.versioned.storage.common.util.Hex.stringToLong;
import static org.projectnessie.versioned.storage.common.util.Ser.putVarInt;
import static org.projectnessie.versioned.storage.common.util.Ser.readVarInt;
import static org.projectnessie.versioned.storage.common.util.Ser.varIntLen;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Nonnull;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import org.projectnessie.nessie.relocated.protobuf.ByteString;

public abstract class ObjId {

    // TODO Should this class actually be merged with the existing `Hash` class,
    //  need to move `Hash` to somewhere else though (project dependency issue ATM).
    public static final ObjId EMPTY_OBJ_ID = objIdHasher("empty").generate();

    public static ObjId zeroLengthObjId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId objIdFromLongs(long l0, long l1, long l2, long l3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId objIdFromByteAccessor(int size, ByteAccessor byteAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the bytes representation of the hash.
     *
     * @return the hash's bytes
     */
    public abstract ByteBuffer asByteBuffer();

    public abstract byte[] asByteArray();

    public abstract byte byteAt(int index);

    public abstract long longAt(int index);

    public ByteString asBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract ByteBuffer serializeTo(ByteBuffer target);

    /**
     * Retrieve the nibble (4 bit part) at the given index.
     *
     * <p>This retrieves the 4-bit value of the hex character from {@link #toString()} at the same
     * index.
     */
    public abstract int nibbleAt(int nibbleIndex);

    /**
     * Return the size of the hash in bytes.
     */
    public abstract int size();

    /**
     * Estimated object size on heap.
     */
    public abstract int heapSize();

    public abstract int serializedSize();

    public static ObjId objIdFromString(@Nonnull String hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId objIdFromBytes(ByteString bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId objIdFromByteArray(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId objIdFromByteBuffer(@Nonnull ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId randomObjId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId deserializeObjId(@Nonnull ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void skipObjId(@Nonnull ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ObjId fromBytes(int len, ByteBuffer bytes) {
        return switch(len) {
            case 0 ->
                ObjIdEmpty.INSTANCE;
            case 32 ->
                new ObjId256(bytes);
            default ->
                {
                    ByteBuffer gen = bytes.duplicate();
                    int lim = gen.position() + len;
                    gen.limit(lim);
                    bytes.position(lim);
                    yield new ObjIdGeneric(gen);
                }
        };
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ObjIdEmpty extends ObjId {

        private static final ByteBuffer BB_EMPTY = ByteBuffer.allocate(0);

        static final ObjId INSTANCE = new ObjIdEmpty();

        private ObjIdEmpty() {
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer asByteBuffer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte[] asByteArray() {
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
        public ByteBuffer serializeTo(ByteBuffer target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int nibbleAt(int nibbleIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int heapSize() {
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
    }

    @VisibleForTesting
    static final class ObjId256 extends ObjId {

        private final long l0;

        private final long l1;

        private final long l2;

        private final long l3;

        private ObjId256(String hash) {
            l0 = stringToLong(hash, 0);
            l1 = stringToLong(hash, 16);
            l2 = stringToLong(hash, 32);
            l3 = stringToLong(hash, 48);
        }

        private ObjId256(ByteBuffer bytes) {
            l0 = bytes.getLong();
            l1 = bytes.getLong();
            l2 = bytes.getLong();
            l3 = bytes.getLong();
        }

        private ObjId256(long l0, long l1, long l2, long l3) {
            this.l0 = l0;
            this.l1 = l1;
            this.l2 = l2;
            this.l3 = l3;
        }

        private ObjId256(ByteString bytes) {
            this(bytes.asReadOnlyByteBuffer());
        }

        public static ObjId random() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static ObjId fromByteAccessor(ByteAccessor byteAt) {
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

        @Override
        public int nibbleAt(int nibbleIndex) {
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
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int heapSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static void longToString(StringBuilder sb, long v) {
            sb.append(hexChar((byte) (v >> 60)));
            sb.append(hexChar((byte) (v >> 56)));
            sb.append(hexChar((byte) (v >> 52)));
            sb.append(hexChar((byte) (v >> 48)));
            sb.append(hexChar((byte) (v >> 44)));
            sb.append(hexChar((byte) (v >> 40)));
            sb.append(hexChar((byte) (v >> 36)));
            sb.append(hexChar((byte) (v >> 32)));
            sb.append(hexChar((byte) (v >> 28)));
            sb.append(hexChar((byte) (v >> 24)));
            sb.append(hexChar((byte) (v >> 20)));
            sb.append(hexChar((byte) (v >> 16)));
            sb.append(hexChar((byte) (v >> 12)));
            sb.append(hexChar((byte) (v >> 8)));
            sb.append(hexChar((byte) (v >> 4)));
            sb.append(hexChar((byte) v));
        }

        @Override
        public ByteBuffer asByteBuffer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte[] asByteArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer serializeTo(ByteBuffer target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ByteBuffer serializeToNoLen(ByteBuffer target) {
            return target.putLong(l0).putLong(l1).putLong(l2).putLong(l3);
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @VisibleForTesting
    static final class ObjIdGeneric extends ObjId {

        private final byte[] bytes;

        private ObjIdGeneric(String hash) {
            int len = hash.length();
            byte[] bytes = new byte[len >> 1];
            for (int i = 0, c = 0; c < len; i++) {
                byte value = (byte) (nibble(hash.charAt(c++)) << 4);
                value |= nibble(hash.charAt(c++));
                bytes[i] = value;
            }
            checkArgument(bytes.length <= 256, "Hashes longer than 256 bytes are not supported");
            this.bytes = bytes;
        }

        private ObjIdGeneric(ByteBuffer bytes) {
            int length = bytes.remaining();
            this.bytes = new byte[length];
            bytes.duplicate().get(this.bytes, 0, length);
        }

        private ObjIdGeneric(ByteString bytes) {
            this(bytes.asReadOnlyByteBuffer());
        }

        @Override
        public int nibbleAt(int nibbleIndex) {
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
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int heapSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer asByteBuffer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte[] asByteArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer serializeTo(ByteBuffer target) {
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
    }

    @FunctionalInterface
    public interface ByteAccessor {

        byte get(int index);
    }
}
