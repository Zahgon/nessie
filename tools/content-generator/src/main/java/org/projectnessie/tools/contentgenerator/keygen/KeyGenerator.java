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
package org.projectnessie.tools.contentgenerator.keygen;

import java.util.List;
import java.util.Random;
import javax.annotation.Nonnull;
import org.immutables.value.Value;

public class KeyGenerator {

    @Value.Immutable
    public interface Params {

        @Value.Default
        default long seed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String pattern();
    }

    @FunctionalInterface
    public interface Func {

        void apply(Random random, StringBuilder target);
    }

    public static KeyGenerator newKeyGenerator(@Nonnull String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KeyGenerator newKeyGenerator(long seed, @Nonnull String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KeyGenerator newKeyGenerator(@Nonnull Params params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Params params;

    private final Random random;

    private final List<Func> generators;

    private KeyGenerator(@Nonnull Params params, @Nonnull List<Func> generators) {
        this.params = params;
        this.random = new Random(params.seed());
        this.generators = generators;
    }

    public String generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void generate(StringBuilder target) {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
