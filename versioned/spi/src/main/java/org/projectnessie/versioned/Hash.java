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
package org.projectnessie.versioned;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Nonnull;
import java.util.Arrays;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.nessie.relocated.protobuf.UnsafeByteOperations;

/**
 * Describes a specific point in time/history. Internally is a binary value but a string
 * representation is available.
 */
public abstract class Hash implements Ref {

    private static final char[] HEX = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    /**
     * Generates a string representation of the hash suitable to be used with {@link #of(String)}.
     */
    public abstract String asString();

    /**
     * Gets the bytes representation of the hash.
     *
     * @return the hash's bytes
     */
    public abstract ByteString asBytes();

    /**
     * Retrieve the nibble (4 bit part) at the given index.
     *
     * <p>This retrieves the 4-bit value of the hex character from {@link #asString()} at the same
     * index..
     */
    public abstract int nibbleAt(int nibbleIndex);

    /**
     * Return the size of the hash in bytes.
     */
    public abstract int size();

    public static Hash of(@Nonnull String hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Hash of(@Nonnull ByteString bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static byte nibble(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static long bytesToLong(ByteString bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static void longToBytes(byte[] arr, int off, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static long stringToLong(String s, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static int nibbleFromLong(long v, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static final class Hash256 extends Hash {

        private final long l0;

        private final long l1;

        private final long l2;

        private final long l3;

        private Hash256(String hash) {
            l0 = stringToLong(hash, 0);
            l1 = stringToLong(hash, 16);
            l2 = stringToLong(hash, 32);
            l3 = stringToLong(hash, 48);
        }

        private Hash256(ByteString bytes) {
            l0 = bytesToLong(bytes, 0);
            l1 = bytesToLong(bytes, 8);
            l2 = bytesToLong(bytes, 16);
            l3 = bytesToLong(bytes, 24);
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
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static void longToString(StringBuilder sb, long v) {
            sb.append(HEX[(int) (v >> 60) & 0xf]);
            sb.append(HEX[(int) (v >> 56) & 0xf]);
            sb.append(HEX[(int) (v >> 52) & 0xf]);
            sb.append(HEX[(int) (v >> 48) & 0xf]);
            sb.append(HEX[(int) (v >> 44) & 0xf]);
            sb.append(HEX[(int) (v >> 40) & 0xf]);
            sb.append(HEX[(int) (v >> 36) & 0xf]);
            sb.append(HEX[(int) (v >> 32) & 0xf]);
            sb.append(HEX[(int) (v >> 28) & 0xf]);
            sb.append(HEX[(int) (v >> 24) & 0xf]);
            sb.append(HEX[(int) (v >> 20) & 0xf]);
            sb.append(HEX[(int) (v >> 16) & 0xf]);
            sb.append(HEX[(int) (v >> 12) & 0xf]);
            sb.append(HEX[(int) (v >> 8) & 0xf]);
            sb.append(HEX[(int) (v >> 4) & 0xf]);
            sb.append(HEX[(int) v & 0xf]);
        }

        @Override
        public ByteString asBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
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
    static final class GenericHash extends Hash {

        private final byte[] bytes;

        private GenericHash(String hash) {
            int len = hash.length();
            byte[] bytes = new byte[len >> 1];
            for (int i = 0, c = 0; c < len; i++) {
                byte value = (byte) (nibble(hash.charAt(c++)) << 4);
                value |= nibble(hash.charAt(c++));
                bytes[i] = value;
            }
            this.bytes = bytes;
        }

        private GenericHash(ByteString bytes) {
            this.bytes = bytes.toByteArray();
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
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteString asBytes() {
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
}
