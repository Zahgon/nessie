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
package org.projectnessie.tools.compatibility.internal;

import static org.projectnessie.tools.compatibility.internal.Util.throwUnchecked;
import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.error.ErrorCode;
import org.projectnessie.error.ImmutableNessieError;
import org.projectnessie.error.NessieError;
import org.projectnessie.model.ser.Views;
import org.projectnessie.tools.compatibility.api.Version;

/**
 * Translates between the current and old Nessie version API and model.
 *
 * <p>Invocations on interfaces are translated using Java {@link Proxy}, model classes are
 * re-serialized using Jackson from within the old Nessie version's class loader and the current
 * (application) class loader.
 */
final class TranslatingVersionNessieApi implements AutoCloseable {

    private final AutoCloseable oldVersionApiInstance;

    private final IdentityHashMap<ClassLoader, Object> objectMappers = new IdentityHashMap<>();

    private final ClassLoader oldVersionClassLoader;

    private final NessieApi proxy;

    private final Version version;

    TranslatingVersionNessieApi(Version version, AutoCloseable oldVersionApiInstance, Class<? extends NessieApi> currentVersionApiType, ClassLoader oldVersionClassLoader) {
        this.version = version;
        this.oldVersionApiInstance = oldVersionApiInstance;
        this.oldVersionClassLoader = oldVersionClassLoader;
        this.proxy = createProxy(oldVersionApiInstance, Thread.currentThread().getContextClassLoader(), oldVersionClassLoader, currentVersionApiType);
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NessieApi getNessieApi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    AutoCloseable getOldVersionApiInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Object[] translateArgs(Object[] args, ClassLoader targetClassLoader, ClassLoader reverseClassLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Throwable translateException(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Object translateObject(Object o, ClassLoader classLoader, ClassLoader reverseClassLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?>[] getAllInterfaces(Class<?> clazz) {
        Set<Class<?>> interfaces = new HashSet<>();
        Collections.addAll(interfaces, clazz.getInterfaces());
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && !superclass.equals(Object.class)) {
            Collections.addAll(interfaces, getAllInterfaces(superclass));
        }
        return interfaces.toArray(new Class<?>[0]);
    }

    @VisibleForTesting
    @SuppressWarnings("ReferenceEquality")
    Object reserialize(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    String serializeWith(ClassLoader classLoader, Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Object deserializeWith(ClassLoader classLoader, String str, String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object jacksonObjectMapper(ClassLoader classLoader) {
        return objectMappers.computeIfAbsent(classLoader, cl -> {
            try {
                Class<?> classObjectMapper = classLoader.loadClass("com.fasterxml.jackson.databind.ObjectMapper");
                return classObjectMapper.getConstructor().newInstance();
            } catch (Exception e) {
                throw throwUnchecked(e);
            }
        });
    }

    @VisibleForTesting
    Class<?>[] translateTypes(ClassLoader classLoader, Class<?>[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static boolean requiresProxy(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static boolean requiresReserialization(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("TypeParameterUnusedInFormals")
    private <T> T createProxy(Object o, ClassLoader classLoader, ClassLoader reverseClassLoader, Class<?>... interfaces) {
        if (o == null) {
            return null;
        }
        Object proxy = Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), interfaces, (proxyInstance, method, args) -> {
            Method targetMethod;
            try {
                targetMethod = o.getClass().getMethod(method.getName(), translateTypes(reverseClassLoader, method.getParameterTypes()));
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(String.format("Method '%s.%s(%s)' does not exist for Nessie version %s.", method.getDeclaringClass().getName(), method.getName(), Arrays.stream(method.getParameterTypes()).map(Object::toString).collect(Collectors.joining(",")), version));
            }
            targetMethod.setAccessible(true);
            try {
                Object result = targetMethod.invoke(o, translateArgs(args, classLoader, reverseClassLoader));
                return translateObject(result, classLoader, reverseClassLoader);
            } catch (InvocationTargetException e) {
                throw translateException(e.getTargetException());
            }
        });
        @SuppressWarnings("unchecked")
        T target = (T) proxy;
        return target;
    }

    static <T extends NessieApi> T unsupportedApiInterfaceProxy(Class<T> declaredType, Version runtimeVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
