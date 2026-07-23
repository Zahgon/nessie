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
import static java.util.Arrays.asList;
import static java.util.Arrays.binarySearch;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import org.projectnessie.nessie.relocated.protobuf.ByteString;

final class StripedIndexImpl<V> implements StoreIndex<V> {

    private final StoreIndex<V>[] stripes;

    private final StoreKey[] firstLastKeys;

    private final IndexLoader<V> indexLoader;

    StripedIndexImpl(@Nonnull StoreIndex<V>[] stripes, @Nonnull StoreKey[] firstLastKeys, IndexLoader<V> indexLoader) {
        checkArgument(stripes.length > 1);
        checkArgument(stripes.length * 2 == firstLastKeys.length, "Number of stripes (%s) must match number of first-last-keys (%s)", stripes.length, firstLastKeys.length);
        for (StoreKey firstLastKey : firstLastKeys) {
            checkArgument(firstLastKey != null, "firstLastKey must not contain any null element");
        }
        this.stripes = stripes;
        this.firstLastKeys = firstLastKeys;
        this.indexLoader = indexLoader;
    }

    @Override
    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StoreIndex<V> loadIfNecessary(Set<StoreKey> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadStripes(int firstIndex, int lastIndex) {
        StoreIndex<V>[] stripes = this.stripes;
        @SuppressWarnings("unchecked")
        StoreIndex<V>[] indexesToLoad = new StoreIndex[stripes.length];
        int cnt = 0;
        for (int idx = firstIndex; idx <= lastIndex; idx++) {
            StoreIndex<V> index = stripes[idx];
            if (!index.isLoaded()) {
                indexesToLoad[idx] = index;
                cnt++;
            }
        }
        if (cnt > 0) {
            loadStripes(indexesToLoad);
        }
    }

    private void loadStripes(StoreIndex<V>[] indexesToLoad) {
        StoreIndex<V>[] stripes = this.stripes;
        StoreIndex<V>[] loadedIndexes = indexLoader.loadIndexes(indexesToLoad);
        for (int i = 0; i < loadedIndexes.length; i++) {
            StoreIndex<V> loaded = loadedIndexes[i];
            if (loaded != null) {
                stripes[i] = loaded;
            }
        }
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
    public int elementCount() {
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

    @Override
    public List<StoreKey> asKeyList() {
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
    public boolean remove(@Nonnull StoreKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StoreIndex<V> mutableStripe(StoreKey key) {
        int i = indexForKey(key);
        StoreIndex<V> stripe = stripes[i];
        if (!stripe.isMutable()) {
            stripes[i] = stripe = stripe.asMutableIndex();
        }
        return stripe;
    }

    @Override
    public void updateAll(Function<StoreIndexElement<V>, V> updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int stripeForExistingKey(StoreKey key) {
        StoreKey[] firstLast = firstLastKeys;
        int i = binarySearch(firstLast, key);
        if (i < 0) {
            i = -i - 1;
            if ((i & 1) == 0) {
                return -1;
            }
        }
        if (i == firstLast.length) {
            return -1;
        }
        i /= 2;
        return i;
    }

    private int indexForKey(StoreKey key) {
        StoreKey[] firstLast = firstLastKeys;
        int i = binarySearch(firstLast, key);
        if (i < 0) {
            i = -i - 1;
        }
        return Math.min(i / 2, (firstLast.length / 2) - 1);
    }

    private static UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException("Striped indexes do not support this operation");
    }
}
