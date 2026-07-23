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

import static java.util.Arrays.asList;
import io.smallrye.config.ConfigMapping;
import io.smallrye.config.ConfigMappingInterface;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.ElementVisitor;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.util.AbstractElementVisitor8;
import javax.tools.StandardLocation;
import jdk.javadoc.doclet.DocletEnvironment;

public class SmallRyeConfigs {

    private final DocletEnvironment env;

    private final ClassLoader classLoader;

    private final Map<String, SmallRyeConfigMappingInfo> configMappingInfos = new HashMap<>();

    private final Map<String, SmallRyeConfigMappingInfo> configMappingByType = new HashMap<>();

    public SmallRyeConfigs(DocletEnvironment env) {
        this.classLoader = env.getJavaFileManager().getClassLoader(StandardLocation.CLASS_PATH);
        this.env = env;
    }

    Collection<SmallRyeConfigMappingInfo> configMappingInfos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String concatWithDot(String s1, String s2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SmallRyeConfigMappingInfo getConfigMappingInfo(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ElementVisitor<Void, Void> visitor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
