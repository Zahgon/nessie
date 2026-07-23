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
package org.projectnessie.catalog.model.schema;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.projectnessie.catalog.model.id.Hashable;
import org.projectnessie.catalog.model.id.NessieIdHasher;
import org.projectnessie.catalog.model.schema.types.NessieType;
import org.projectnessie.catalog.model.schema.types.NessieTypeSpec;

public interface NessieFieldTransform extends Hashable {

    static NessieFieldTransform fromString(String transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform truncate(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform bucket(int buckets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform year() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform month() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform day() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform hour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform voidTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NessieTypeSpec transformedType(NessieTypeSpec sourceType);

    static NessieFieldTransform unknownTransform(String transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

@SuppressWarnings("OneTopLevelClass")
final class TransformParser {

    private TransformParser() {
    }

    static final Pattern PATTERN = Pattern.compile("(\\w+)\\[(\\d+)]");

    static final NessieFieldTransform IDENTITY = new Identity();

    static final NessieFieldTransform YEAR = new Year();

    static final NessieFieldTransform MONTH = new Month();

    static final NessieFieldTransform DAY = new Day();

    static final NessieFieldTransform HOUR = new Hour();

    static final NessieFieldTransform VOID = new Void();

    static final class Truncate implements NessieFieldTransform {

        private final int width;

        Truncate(int width) {
            this.width = width;
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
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

    static final class Bucket implements NessieFieldTransform {

        private final int buckets;

        Bucket(int buckets) {
            this.buckets = buckets;
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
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

    static final class Identity implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    static final class Year implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    static final class Month implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    static final class Day implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    static final class Hour implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    @SuppressWarnings("JavaLangClash")
    static final class Void implements NessieFieldTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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

    static final class Unknown implements NessieFieldTransform {

        private final String transform;

        Unknown(String transform) {
            this.transform = transform;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void hash(NessieIdHasher idHasher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NessieTypeSpec transformedType(NessieTypeSpec sourceType) {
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
}
