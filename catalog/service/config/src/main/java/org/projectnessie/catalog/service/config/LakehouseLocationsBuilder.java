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
package org.projectnessie.catalog.service.config;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.projectnessie.catalog.files.config.AdlsFileSystemOptions;
import org.projectnessie.catalog.files.config.AdlsNamedFileSystemOptions;
import org.projectnessie.catalog.files.config.BucketOptions;
import org.projectnessie.catalog.files.config.GcsBucketOptions;
import org.projectnessie.catalog.files.config.GcsNamedBucketOptions;
import org.projectnessie.catalog.files.config.PerBucket;
import org.projectnessie.catalog.files.config.S3BucketOptions;
import org.projectnessie.catalog.files.config.S3NamedBucketOptions;
import org.projectnessie.storage.uri.StorageUri;

final class LakehouseLocationsBuilder {

    public static LakehouseLocations build(LakehouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <N extends PerBucket, D extends BucketOptions> LakehouseStorageLocations<N, D> buildLakehouseStorageLocations(String schema, Map<String, N> buckets, Optional<D> defaultOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
