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
package org.apache.spark.sql.execution.datasources.v2;

import static java.nio.charset.StandardCharsets.UTF_8;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.Map;
import java.util.Optional;
import org.apache.iceberg.CachingCatalog;
import org.apache.iceberg.catalog.Catalog;
import org.apache.iceberg.spark.source.HasIcebergCatalog;
import org.apache.spark.SparkContext;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.connector.catalog.CatalogPlugin;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.client.NessieClientBuilder;
import org.projectnessie.client.NessieConfigConstants;
import org.projectnessie.client.api.NessieApiV1;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.client.config.NessieClientConfigSource;

public final class CatalogUtils {

    private CatalogUtils() {
    }

    public static CatalogBridge buildBridge(CatalogPlugin currentCatalog, String catalog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieApiV1 buildApi(NessieClientConfigSource nessieClientConfigMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String refFromRestPrefix(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<String> warehouseFromRestPrefix(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParsedReference referenceFromRestPrefix(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String decodePrefix(String prefix) {
        prefix = URLDecoder.decode(prefix, UTF_8);
        return prefix;
    }

    static Map<String, String> propertiesFromCatalog(Catalog icebergCatalog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Catalog unwrapCachingCatalog(Catalog icebergCatalog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resolveViaEnvironment(Map<String, String> properties, String property, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String resolveOAuthScope(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Credential resolveCredential(Map<String, String> catalogProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Credential parseIcebergCredential(String credential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void reinitializeCatalog(Catalog catalog, Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Credential {

        final String clientId;

        final String secret;

        Credential(String clientId, String secret) {
            this.clientId = clientId;
            this.secret = secret;
        }
    }
}
