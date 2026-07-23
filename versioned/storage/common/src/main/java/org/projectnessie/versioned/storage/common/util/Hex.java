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
package org.projectnessie.versioned.storage.common.util;

public final class Hex {

    private static final char[] HEX = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    private Hex() {
    }

    public static char hexChar(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long stringToLong(String s, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int nibbleFromLong(long v, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte byteFromLong(long v, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte nibble(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
