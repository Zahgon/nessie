/*
 * Copyright (C) 2023 Dremio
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
package org.projectnessie.catalog.formats.iceberg;

import org.projectnessie.catalog.formats.iceberg.manifest.Avro;
import org.projectnessie.catalog.formats.iceberg.manifest.AvroBundle;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;
import tools.jackson.databind.ObjectWriter;
import tools.jackson.databind.json.JsonMapper;

public enum IcebergSpec {

    V1(IcebergSpecV1.class, 1), V2(IcebergSpecV2.class, 2);

    private final Class<?> jsonView;

    private final int version;

    IcebergSpec(Class<?> jsonView, int version) {
        this.jsonView = jsonView;
        this.version = version;
    }

    public Class<?> jsonView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int version() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader jsonReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectWriter jsonWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AvroBundle avroBundle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergSpec forVersion(int version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class IcebergSpecV1 {

        private IcebergSpecV1() {
        }
    }

    public static final class IcebergSpecV2 {

        private IcebergSpecV2() {
        }
    }

    private static final class IcebergJsonReadersWriters {

        static final ObjectMapper mapper;

        static final ObjectReader readerV1;

        static final ObjectReader readerV2;

        static final ObjectWriter writerV1;

        static final ObjectWriter writerV2;

        static {
            mapper = JsonMapper.builder().enable(MapperFeature.DEFAULT_VIEW_INCLUSION).build();
            readerV1 = mapper.readerWithView(IcebergSpecV1.class);
            readerV2 = mapper.readerWithView(IcebergSpecV2.class);
            writerV1 = mapper.writerWithView(IcebergSpecV1.class);
            writerV2 = mapper.writerWithView(IcebergSpecV2.class);
        }
    }
}
