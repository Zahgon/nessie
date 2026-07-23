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
package org.projectnessie.versioned;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.model.Validation.RELATIVE_COMMIT_SPEC_PART_PATTERN;
import static org.projectnessie.versioned.RelativeCommitSpec.Type.TIMESTAMP_MILLIS_EPOCH;
import static org.projectnessie.versioned.RelativeCommitSpec.Type.typeForMnemonic;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import org.immutables.value.Value;

@Value.Immutable
public abstract class RelativeCommitSpec {

    @Value.Parameter(order = 1)
    public abstract Type type();

    /**
     * Value for {@link Type#N_TH_PREDECESSOR} and {@link Type#N_TH_PARENT}.
     */
    @Value.Parameter(order = 2)
    public abstract long longValue();

    /**
     * Value for {@link Type#TIMESTAMP_MILLIS_EPOCH}.
     */
    @Value.Parameter(order = 3)
    public abstract Instant instantValue();

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RelativeCommitSpec> parseRelativeSpecs(String relativeSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelativeCommitSpec relativeCommitSpec(char mnemonic, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelativeCommitSpec relativeCommitSpec(Type type, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelativeCommitSpec relativeCommitSpec(Type type, long num, Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Type {

        TIMESTAMP_MILLIS_EPOCH('*'), N_TH_PREDECESSOR('~'), N_TH_PARENT('^');

        static Type typeForMnemonic(char mnemonic) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final char mnemonic;

        Type(char mnemonic) {
            this.mnemonic = mnemonic;
        }

        public char mnemonic() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
