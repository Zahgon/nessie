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
package org.projectnessie.versioned.storage.common.indexes;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.versioned.storage.common.indexes.IndexLoader.notLoading;
import jakarta.annotation.Nonnull;
import java.util.List;
import java.util.function.Supplier;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;

/**
 * Factory methods for store indexes.
 */
public final class StoreIndexes {

    private StoreIndexes() {
    }

    public static <V> StoreIndex<V> emptyImmutableIndex(ElementSerializer<V> serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> newStoreIndex(ElementSerializer<V> serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> deserializeStoreIndex(ByteString serialized, ElementSerializer<V> ser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> lazyStoreIndex(Supplier<StoreIndex<V>> supplier, StoreKey firstKey, StoreKey lastKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> lazyStoreIndex(Supplier<StoreIndex<V>> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> layeredIndex(StoreIndex<V> reference, StoreIndex<V> updates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> indexFromStripes(List<StoreIndex<V>> stripes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StoreIndex<V> indexFromSplits(@Nonnull List<StoreIndex<V>> stripes, @Nonnull List<StoreKey> firstLastKeys, IndexLoader<V> indexLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
