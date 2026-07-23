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

import static javax.lang.model.element.ElementKind.FIELD;
import com.sun.source.doctree.DocCommentTree;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.lang.model.element.ElementVisitor;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.util.AbstractElementVisitor8;
import jdk.javadoc.doclet.DocletEnvironment;
import org.projectnessie.nessie.docgen.annotations.ConfigDocs.ConfigItem;

public class PropertiesConfigPageGroup {

    public static final Set<Modifier> EXPECTED_FIELD_MODIFIERS = Set.of(Modifier.FINAL, Modifier.STATIC);

    private final String name;

    private final Map<String, List<PropertiesConfigItem>> items = new LinkedHashMap<>();

    public PropertiesConfigPageGroup(String name) {
        this.name = name;
    }

    public Map<String, Iterable<PropertiesConfigItem>> sectionItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEachSection(BiConsumer<String, Iterable<PropertiesConfigItem>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ElementVisitor<Void, DocletEnvironment> visitor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
