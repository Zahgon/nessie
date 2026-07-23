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

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.UUID.nameUUIDFromBytes;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import org.projectnessie.tools.contentgenerator.keygen.KeyGenerator.Func;

public final class Functions {

    private Functions() {
    }

    public static FuncGenerator resolveFunction(String function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Map<String, FuncGenerator> FUNCTIONS = new HashMap<>();

    static {
        FUNCTIONS.put("uuid", params -> new UuidFunc());
        FUNCTIONS.put("int", params -> {
            long bound = FuncGenerator.longParam(params);
            return new IntFunc(bound);
        });
        FUNCTIONS.put("string", params -> {
            int len = FuncGenerator.intParam(params);
            return new StringFunc(len);
        });
        FUNCTIONS.put("seq", params -> {
            int offset = FuncGenerator.intParam(params);
            return new SeqFunc(offset);
        });
        FUNCTIONS.put("prob", params -> {
            double prob = FuncGenerator.doubleParam(params);
            Func func = FuncGenerator.funcParam(params);
            return new ProbFunc(prob, func);
        });
        FUNCTIONS.put("every", params -> {
            int seq = FuncGenerator.intParam(params);
            Func func = FuncGenerator.funcParam(params);
            return new EveryFunc(seq, func);
        });
    }

    @FunctionalInterface
    public interface FuncGenerator {

        Func generate(Queue<String> params);

        static double doubleParam(Queue<String> params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static int intParam(Queue<String> params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static long longParam(Queue<String> params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Func funcParam(Queue<String> params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class UuidFunc implements Func {

        UuidFunc() {
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IntFunc implements Func {

        private final long bound;

        IntFunc(long bound) {
            checkArgument(bound > 0, "Bound for random must be positive");
            this.bound = bound;
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class StringFunc implements Func {

        private final int len;

        private static final char[] CHARS = ("ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz" + "0123456789" + " ._-").toCharArray();

        StringFunc(int len) {
            this.len = len;
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SeqFunc implements Func {

        private int num;

        SeqFunc(int offset) {
            this.num = offset;
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class EveryFunc implements Func {

        private final int seq;

        private final Func delegate;

        private int num;

        private String current;

        EveryFunc(int seq, Func delegate) {
            this.seq = this.num = seq;
            this.delegate = delegate;
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ProbFunc implements Func {

        private final double prob;

        private final Func delegate;

        private String current;

        ProbFunc(double prob, Func delegate) {
            this.prob = prob;
            this.delegate = delegate;
        }

        @Override
        public void apply(Random random, StringBuilder target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
