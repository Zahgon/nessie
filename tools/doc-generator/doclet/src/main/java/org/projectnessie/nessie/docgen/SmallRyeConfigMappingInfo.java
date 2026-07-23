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
import io.smallrye.config.ConfigMapping.NamingStrategy;
import io.smallrye.config.ConfigMappingInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ElementVisitor;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeKind;
import javax.lang.model.util.AbstractElementVisitor8;
import jdk.javadoc.doclet.DocletEnvironment;

public final class SmallRyeConfigMappingInfo {

    private final String prefix;

    private final List<ConfigMappingInterface> configMappingInterfaces = new ArrayList<>();

    private final Map<String, List<ExecutableElement>> methodExecutables = new HashMap<>();

    private final Set<String> propertiesMethodNameOrder = new LinkedHashSet<>();

    private final Map<String, ConfigMappingInterface.Property> methodNameToProperty = new LinkedHashMap<>();

    private DocCommentTree typeComment;

    private TypeElement element;

    SmallRyeConfigMappingInfo(String prefix) {
        this.prefix = prefix;
    }

    public Stream<SmallRyeConfigPropertyInfo> properties(DocletEnvironment env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String prefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TypeElement element() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DocCommentTree typeComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SmallRyeConfigPropertyInfo buildPropertyInfo(DocletEnvironment env, String methodName) {
        ConfigMappingInterface.Property property = methodNameToProperty.get(methodName);
        if (property == null) {
            return null;
        }
        DocCommentTree doc = null;
        List<ExecutableElement> executables = methodExecutables.get(methodName);
        if (executables == null) {
            return null;
        }
        ExecutableElement docExec = null;
        for (ExecutableElement executable : executables) {
            if (doc == null) {
                doc = env.getDocTrees().getDocCommentTree(executable);
                if (doc != null) {
                    docExec = executable;
                }
            }
        }
        if (docExec == null) {
            docExec = executables.get(0);
        }
        NamingStrategy namingStrategy = configMappingInterfaces.isEmpty() ? NamingStrategy.KEBAB_CASE : configMappingInterfaces.get(0).getNamingStrategy();
        String propertyName = property.getPropertyName(namingStrategy);
        return new SmallRyeConfigPropertyInfo(docExec, property, propertyName, doc);
    }

    void processType(DocletEnvironment env, ConfigMappingInterface configMappingInterface, TypeElement typeElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final ElementVisitor<Void, Void> executablesVisitor = new AbstractElementVisitor8<>() {

        @Override
        public Void visitType(TypeElement e, Void unused) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitExecutable(ExecutableElement e, Void unused) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitPackage(PackageElement e, Void unused) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitVariable(VariableElement e, Void unused) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitTypeParameter(TypeParameterElement e, Void unused) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };
}
