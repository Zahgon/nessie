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
package org.projectnessie.catalog.formats.iceberg.meta;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.projectnessie.catalog.formats.iceberg.types.IcebergType;

public interface IcebergTransform {

    static IcebergTransform fromString(String transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform truncate(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform bucket(int buckets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform year() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform month() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform day() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform hour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform voidTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    IcebergType transformedType(IcebergType sourceType);

    static IcebergTransform unknownTransform(String transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

@SuppressWarnings("OneTopLevelClass")
final class TransformParser {

    private TransformParser() {
    }

    static final Pattern PATTERN = Pattern.compile("(\\w+)\\[(\\d+)]");

    static final IcebergTransform IDENTITY = new Identity();

    static final IcebergTransform YEAR = new Year();

    static final IcebergTransform MONTH = new Month();

    static final IcebergTransform DAY = new Day();

    static final IcebergTransform HOUR = new Hour();

    static final IcebergTransform VOID = new Void();

    static final class Truncate implements IcebergTransform {

        private final int width;

        Truncate(int width) {
            this.width = width;
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Bucket implements IcebergTransform {

        private final int buckets;

        Bucket(int buckets) {
            this.buckets = buckets;
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Identity implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Year implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Month implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Day implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Hour implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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
    static final class Void implements IcebergTransform {

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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

    static final class Unknown implements IcebergTransform {

        private final String transform;

        Unknown(String transform) {
            this.transform = transform;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IcebergType transformedType(IcebergType sourceType) {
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
