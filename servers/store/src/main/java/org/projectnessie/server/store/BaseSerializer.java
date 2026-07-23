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
package org.projectnessie.server.store;

import static com.google.common.base.Preconditions.checkArgument;
import java.util.function.Supplier;
import org.projectnessie.model.Content;
import org.projectnessie.model.IcebergTable;
import org.projectnessie.model.IcebergView;
import org.projectnessie.model.ImmutableDeltaLakeTable;
import org.projectnessie.model.ImmutableIcebergTable;
import org.projectnessie.model.ImmutableIcebergView;
import org.projectnessie.model.ImmutableUDF;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.UDF;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.nessie.relocated.protobuf.InvalidProtocolBufferException;
import org.projectnessie.server.store.proto.ObjectTypes;
import org.projectnessie.versioned.store.ContentSerializer;

/**
 * Common content serialization functionality for Iceberg tables+views, Delta Lake tables +
 * namespaces.
 */
@SuppressWarnings("deprecation")
abstract class BaseSerializer<C extends Content> implements ContentSerializer<C> {

    @Override
    public ByteString toStoreOnReferenceState(C content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C valueFromStore(ByteString onReferenceValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract C valueFromStore(ObjectTypes.Content content);

    static ImmutableDeltaLakeTable valueFromStoreDeltaLakeTable(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static UDF valueFromStoreUDF(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Namespace valueFromStoreNamespace(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTable valueFromStoreIcebergTable(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergView valueFromStoreIcebergView(ObjectTypes.Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IllegalArgumentException noIcebergMetadataPointer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void toStoreOnRefState(C content, ObjectTypes.Content.Builder builder);

    static ObjectTypes.Content parse(ByteString value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class IcebergMetadataPointerSupplier implements Supplier<String> {

        private final Supplier<ByteString> globalState;

        IcebergMetadataPointerSupplier(Supplier<ByteString> globalState) {
            this.globalState = globalState;
        }

        @Override
        public String get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
