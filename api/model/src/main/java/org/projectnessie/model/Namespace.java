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
package org.projectnessie.model;

import static java.lang.String.format;
import static org.projectnessie.model.Namespace.Empty.EMPTY_NAMESPACE;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import org.immutables.value.Value;
import org.immutables.value.Value.Derived;

/**
 * For a given table name <b>a.b.c.tableName</b>, the {@link Namespace} would be the prefix
 * <b>a.b.c</b>, since the last element <b>tableName</b> always represents the name of the actual
 * table and is not included in the {@link Namespace} itself. Therefore, the {@link Namespace} is
 * always consisting of the first <b>N-1</b> elements.
 */
@Value.Immutable
@JsonSerialize(as = ImmutableNamespace.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableNamespace.class)
@JsonDeserialize(as = ImmutableNamespace.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableNamespace.class)
@JsonTypeName("NAMESPACE")
public abstract class Namespace extends Content implements Elements {

    /**
     * This separate static class is needed to prevent class loader deadlocks.
     */
    public static final class Empty {

        private Empty() {
        }

        public static final Namespace EMPTY_NAMESPACE = builder().build();
    }

    /**
     * Refactor all code references to this constant to use {@link Empty#EMPTY_NAMESPACE}, there's a
     * non-zero risk of causing a class loader deadlock.
     */
    @Deprecated
    public static final Namespace EMPTY = builder().elements(Collections.emptyList()).build();

    public static ImmutableNamespace.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @jakarta.validation.constraints.NotNull
    @Derived
    @JsonIgnore
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @jakarta.validation.constraints.NotNull
    @Override
    public abstract List<String> getElements();

    @JsonIgnore
    @Value.Redacted
    @Override
    public String[] getElementsArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    @Override
    public int getElementCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    public Namespace getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    public Namespace getParentOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @jakarta.validation.constraints.NotNull
    @JsonInclude(Include.NON_EMPTY)
    public abstract Map<String, String> getProperties();

    @Override
    public abstract Namespace withId(String id);

    public static Namespace of(ContentKey contentKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace of(String... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace of(Map<String, String> properties, String... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Check
    protected void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace of(List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace of(List<String> elements, Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace parse(String identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSameOrSubElementOf(Namespace parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Namespace fromPathString(String encoded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Value.NonAttribute
    @JsonIgnore
    public String toPathString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Value.NonAttribute
    @JsonIgnore
    public String toPathStringEscaped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Value.NonAttribute
    @JsonIgnore
    public String toCanonicalString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContentKey toContentKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
