/*
 * Copyright (C) 2024 Dremio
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
package org.projectnessie.nessie.docgen;

import com.sun.source.doctree.DocCommentTree;
import io.smallrye.config.ConfigMappingInterface.CollectionProperty;
import io.smallrye.config.ConfigMappingInterface.LeafProperty;
import io.smallrye.config.ConfigMappingInterface.MapProperty;
import io.smallrye.config.ConfigMappingInterface.MayBeOptionalProperty;
import io.smallrye.config.ConfigMappingInterface.PrimitiveProperty;
import io.smallrye.config.ConfigMappingInterface.Property;
import java.net.URI;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.stream.Collectors;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import org.projectnessie.nessie.docgen.annotations.ConfigDocs.ConfigItem;
import org.projectnessie.nessie.docgen.annotations.ConfigDocs.ConfigPropertyName;

public class SmallRyeConfigPropertyInfo implements PropertyInfo {

    private final Property property;

    private final String propertyName;

    private final DocCommentTree doc;

    private final ExecutableElement element;

    SmallRyeConfigPropertyInfo(ExecutableElement element, Property property, String propertyName, DocCommentTree doc) {
        this.element = element;
        this.property = property;
        this.propertyName = propertyName;
        this.doc = doc;
    }

    @Override
    public Element propertyElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String propertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> prefixOverride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sectionDocFromType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String propertySuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String simplifiedTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSettableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Class<?>> groupType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSettableType(Property property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String simplifiedTypeName(Property property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DocCommentTree doc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String defaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String defaultValue(Property property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
