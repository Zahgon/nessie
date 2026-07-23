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

import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import org.apache.spark.SparkConf;
import org.apache.spark.SparkContext;
import org.apache.spark.sql.connector.catalog.CatalogPlugin;
import org.apache.spark.sql.util.CaseInsensitiveStringMap;
import org.projectnessie.client.api.NessieApiV1;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.error.NessieReferenceNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Reference;
import org.projectnessie.model.Tag;
import scala.Tuple2;

final class NessieCatalogBridge implements CatalogBridge {

    private final SparkContext sparkContext;

    private final NessieApiV1 api;

    private final CatalogPlugin currentCatalog;

    private final String catalogName;

    private final String confPrefix;

    NessieCatalogBridge(SparkContext sparkContext, CatalogPlugin currentCatalog, String catalogName) {
        this.sparkContext = sparkContext;
        this.currentCatalog = currentCatalog;
        this.catalogName = catalogName;
        this.confPrefix = "spark.sql.catalog." + catalogName + ".";
        SparkConf sparkConf = sparkContext.conf();
        Map<String, String> catalogConf = Arrays.stream(sparkConf.getAllWithPrefix(confPrefix)).collect(Collectors.toMap(Tuple2::_1, Tuple2::_2));
        this.api = CatalogUtils.buildApi(x -> catalogConf.get(x.replace("nessie.", "")));
    }

    @Override
    public Reference getCurrentRef() throws NessieReferenceNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCurrentRefForSpark(Reference ref, boolean configureRefAtHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieApiV1 api() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CatalogPlugin currentCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
