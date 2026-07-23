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

import static org.junit.platform.commons.support.AnnotationSupport.findRepeatableAnnotations;
import static org.projectnessie.tools.compatibility.internal.TranslatingVersionNessieApi.unsupportedApiInterfaceProxy;
import static org.projectnessie.tools.compatibility.internal.Util.extensionStore;
import static org.projectnessie.tools.compatibility.internal.Util.throwUnchecked;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.projectnessie.client.api.NessieApi;
import org.projectnessie.tools.compatibility.api.NessieAPI;
import org.projectnessie.tools.compatibility.api.NessieApiBuilderProperty;
import org.projectnessie.tools.compatibility.api.Version;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

abstract class AbstractNessieApiHolder implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractNessieApiHolder.class);

    protected final ClientKey clientKey;

    static Object apiInstanceForField(ExtensionContext context, Field field, Version version, Function<ExtensionContext, NessieServer> nessieServerSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ClientKey createClientKey(ExtensionContext context, Field field, Version version, Function<ExtensionContext, NessieServer> nessieServerSupplier) {
        // This method is only called for fields that are annotated with NessieAPI.
        NessieAPI nessieAPI = field.getAnnotation(NessieAPI.class);
        @SuppressWarnings("unchecked")
        Class<? extends NessieApi> apiType = (Class<? extends NessieApi>) field.getType();
        Map<String, String> configs = buildApiBuilderConfig(context, field, apiType, nessieServerSupplier);
        return new ClientKey(version, nessieAPI.builderClassName(), apiType, configs);
    }

    private static Map<String, String> buildApiBuilderConfig(ExtensionContext context, Field field, Class<? extends NessieApi> apiType, Function<ExtensionContext, NessieServer> nessieServerSupplier) {
        Map<String, String> configs = new HashMap<>();
        findRepeatableAnnotations(field, NessieApiBuilderProperty.class).forEach(prop -> configs.put(prop.name(), prop.value()));
        NessieServer nessieServer = nessieServerSupplier.apply(context);
        URI uri = nessieServer.getUri(apiType);
        if (uri != null) {
            configs.put("nessie.uri", uri.toString());
        }
        return configs;
    }

    protected AbstractNessieApiHolder(ClientKey clientKey) {
        this.clientKey = clientKey;
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract NessieApi getApiInstance();

    protected static AutoCloseable createNessieClient(ClassLoader classLoader, ClientKey clientKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNessieApiCompatibilityException(InvocationTargetException e) {
        return e.getCause() != null && e.getCause().getClass().getSimpleName().equals("NessieApiCompatibilityException");
    }
}
