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
package org.projectnessie.versioned.storage.common.indexes;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;
import static java.lang.Character.isSurrogate;
import static java.lang.Character.isSurrogatePair;
import static java.lang.Character.toCodePoint;
import com.google.common.annotations.VisibleForTesting;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Represents a key in a {@link StoreIndex}, optimized for performance (CPU + heap).
 *
 * <p>Note that this key does not map exactly to a (user facing) <em>Nessie content keys</em>. Keys
 * at the storage level are finer grained.
 */
public final class StoreKey implements Comparable<StoreKey> {

    /**
     * Maximum number of characters in a key. Note: characters can take up to 3 bytes via UTF-8.
     */
    public static final int MAX_LENGTH = 500;

    /**
     * Contains the {@code char 0} separated key representation.
     */
    private final String key;

    private StoreKey(String key) {
        this.key = key;
    }

    public String rawString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(StoreKey that) {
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

    public static StoreKey keyFromString(String rawString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StoreKey key(String... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StoreKey key(List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void checkElement(String element) {
        checkArgument(element != null && !element.isEmpty(), "Empty key elements are not allowed");
    }

    public ByteBuffer serialize(ByteBuffer keySerializationBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static void putString(ByteBuffer buffer, String s, boolean shortened) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    private interface BufferPut {

        boolean bufferPut(ByteBuffer buffer, byte b);
    }

    public static void skipKey(ByteBuffer src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StoreKey deserializeKey(ByteBuffer src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StoreKey check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean startsWith(StoreKey prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean startsWithElementsOrParts(StoreKey prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean endsWithElement(String element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
