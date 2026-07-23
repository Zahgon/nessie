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

import static java.util.Collections.singletonList;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import org.projectnessie.nessie.relocated.protobuf.ByteString;

/**
 * Combines two {@link StoreIndex store indexes}, where one index serves as the "reference" and the
 * other containing "updates".
 *
 * <p>A layered index contains all keys from both indexes. The value of a key that is present in
 * both indexes will be provided from the "updates" index.
 */
final class LayeredIndexImpl<V> implements StoreIndex<V> {

    private final StoreIndex<V> reference;

    private final StoreIndex<V> updates;

    LayeredIndexImpl(StoreIndex<V> reference, StoreIndex<V> updates) {
        this.reference = reference;
        this.updates = updates;
    }

    @Override
    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StoreIndex<V> loadIfNecessary(Set<StoreKey> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLoaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StoreIndex<V> asMutableIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StoreIndex<V>> divide(int parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StoreIndex<V>> stripes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("UnusedVariable")
    public int elementCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StoreKey> asKeyList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int estimatedSerializedSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(@Nonnull StoreKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public StoreIndexElement<V> get(@Nonnull StoreKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public StoreKey first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public StoreKey last() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Iterator<StoreIndexElement<V>> iterator(@Nullable StoreKey begin, @Nullable StoreKey end, boolean prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public ByteString serialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(@Nonnull StoreIndexElement<V> element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateAll(Function<StoreIndexElement<V>, V> updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(@Nonnull StoreKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException("Layered indexes do not support updates");
    }
}
