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

import static org.projectnessie.model.Util.DOT_STRING;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.immutables.value.Value;

/**
 * Key for the content of an object.
 *
 * <p>For URL encoding, embedded periods within a segment are replaced with zero byte values before
 * passing in a url string.
 */
@Value.Immutable
@JsonSerialize(as = ImmutableContentKey.class)
@tools.jackson.databind.annotation.JsonSerialize(as = ImmutableContentKey.class)
@JsonDeserialize(as = ImmutableContentKey.class)
@tools.jackson.databind.annotation.JsonDeserialize(as = ImmutableContentKey.class)
public abstract class ContentKey implements Comparable<ContentKey>, Elements {

    /**
     * Maximum number of characters in a key. Note: characters can take up to 3 bytes via UTF-8.
     */
    public static final int MAX_LENGTH = 500;

    /**
     * Maximum number of elements.
     */
    public static final int MAX_ELEMENTS = 20;

    @NotNull
    @jakarta.validation.constraints.NotNull
    @Size
    @jakarta.validation.constraints.Size(min = 1)
    @Value.Parameter(order = 1)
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
    public Namespace getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Value.Redacted
    public ContentKey getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    public ContentKey truncateToLength(int targetMaxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<String> truncateToLengthElements(List<String> elements, int targetMaxLength) {
        int len = elements.size();
        if (len <= targetMaxLength) {
            return elements;
        }
        return elements.subList(0, targetMaxLength);
    }

    public boolean startsWith(ContentKey other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean startsWith(Namespace other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean startsWith(List<String> elements, List<String> otherElements) {
        int len = elements.size();
        int otherLen = otherElements.size();
        if (otherLen > len) {
            return false;
        }
        for (int i = 0; i < otherLen; i++) {
            if (!elements.get(i).equals(otherElements.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static ContentKey of(Namespace namespace, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContentKey of(String... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonCreator
    public static ContentKey of(@JsonProperty("elements") List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Check
    protected void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContentKey fromPathString(String encoded) {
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

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int compareTo(ContentKey that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
