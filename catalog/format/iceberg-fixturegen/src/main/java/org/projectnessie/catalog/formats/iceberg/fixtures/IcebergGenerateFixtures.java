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
package org.projectnessie.catalog.formats.iceberg.fixtures;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Collections.singletonList;
import static java.util.UUID.randomUUID;
import static org.projectnessie.catalog.formats.iceberg.fixtures.IcebergFixtures.tableMetadataSimple;
import static org.projectnessie.catalog.formats.iceberg.fixtures.IcebergFixtures.viewMetadataSimple;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.zip.GZIPOutputStream;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSnapshot;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSortOrder;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewMetadata;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

public class IcebergGenerateFixtures {

    private static final ObjectMapper MAPPER = JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build();

    private IcebergGenerateFixtures() {
    }

    @FunctionalInterface
    public interface ObjectWriter {

        String write(URI name, byte[] data);
    }

    public static ObjectWriter objectWriterForPath(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCompressedMetadataForTable(ObjectWriter writer, int icebergSpecVersion) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCompressedMetadataForView(ObjectWriter writer, int icebergSpecVersion) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateSimpleMetadata(ObjectWriter writer, int icebergSpecVersion) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateSimpleMetadataForView(ObjectWriter writer, int icebergSpecVersion) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateMetadataWithManifestList(String basePath, ObjectWriter writer) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateMetadataWithManifestList(String basePath, ObjectWriter writer, Consumer<IcebergTableMetadata> metadataConsumer) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateMetadataWithManifests(String basePath, ObjectWriter writer) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
