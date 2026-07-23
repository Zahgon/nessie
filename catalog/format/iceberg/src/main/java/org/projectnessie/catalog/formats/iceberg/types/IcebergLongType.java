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
package org.projectnessie.catalog.formats.iceberg.types;

import java.nio.ByteBuffer;
import org.apache.avro.Schema;

public final class IcebergLongType extends IcebergPrimitiveType {

    private static final Schema LONG_SCHEMA = Schema.create(Schema.Type.LONG);

    @Override
    public String type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Schema avroSchema(int fieldId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serializeSingleValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object deserializeSingleValue(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte[] serializeLong(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long deserializeLong(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
