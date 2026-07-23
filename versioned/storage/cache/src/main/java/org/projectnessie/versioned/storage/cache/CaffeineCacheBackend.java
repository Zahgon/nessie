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
package org.projectnessie.versioned.storage.cache;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.TimeUnit.MICROSECONDS;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.projectnessie.versioned.storage.common.persist.ObjType.CACHE_UNLIMITED;
import static org.projectnessie.versioned.storage.common.persist.ObjType.NOT_CACHED;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeReference;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeReference;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Expiry;
import com.github.benmanes.caffeine.cache.Scheduler;
import com.google.common.annotations.VisibleForTesting;
import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.binder.BaseUnits;
import io.micrometer.core.instrument.binder.cache.CaffeineStatsCounter;
import jakarta.annotation.Nonnull;
import java.lang.ref.SoftReference;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.IntConsumer;
import java.util.function.LongSupplier;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.serialize.ProtoSerialization;

class CaffeineCacheBackend implements CacheBackend {

    public static final String CACHE_NAME = "nessie-objects";

    private static final CacheKeyValue NON_EXISTING_SENTINEL = new CacheKeyValue("x", ObjId.EMPTY_OBJ_ID, 0L, new byte[0], null, false);

    static final long ONE_MB = 1024L * 1024L;

    public static final String METER_CACHE_CAPACITY_MB = "cache_capacity_mb";

    public static final String METER_CACHE_CAPACITY = "cache.capacity";

    public static final String METER_CACHE_ADMIT_CAPACITY = "cache.capacity.admitted";

    public static final String METER_CACHE_WEIGHT = "cache.weight";

    public static final String METER_CACHE_REJECTED_WEIGHT = "cache.rejected-weight";

    private final CacheConfig config;

    final Cache<CacheKeyValue, CacheKeyValue> cache;

    private final long refCacheTtlNanos;

    private final long refCacheNegativeTtlNanos;

    private final boolean enableSoftReferences;

    private final long admitWeight;

    private final AtomicLong rejections = new AtomicLong();

    private final IntConsumer rejectionsWeight;

    private final LongSupplier weightSupplier;

    CaffeineCacheBackend(CacheConfig config) {
        this.config = config;
        refCacheTtlNanos = config.referenceTtl().orElse(Duration.ZERO).toNanos();
        refCacheNegativeTtlNanos = config.referenceNegativeTtl().orElse(Duration.ZERO).toNanos();
        enableSoftReferences = config.enableSoftReferences().orElse(false);
        var maxWeight = config.capacityMb() * ONE_MB;
        admitWeight = maxWeight + (long) (maxWeight * config.cacheCapacityOvershoot());
        Caffeine<CacheKeyValue, CacheKeyValue> cacheBuilder = Caffeine.newBuilder().executor(config.executor()).scheduler(Scheduler.systemScheduler()).ticker(config.clockNanos()::getAsLong).maximumWeight(maxWeight).weigher(this::weigher).expireAfter(new Expiry<>() {

            @Override
            public long expireAfterCreate(@Nonnull CacheKeyValue key, @Nonnull CacheKeyValue value, long currentTimeNanos) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public long expireAfterUpdate(@Nonnull CacheKeyValue key, @Nonnull CacheKeyValue value, long currentTimeNanos, long currentDurationNanos) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public long expireAfterRead(@Nonnull CacheKeyValue key, @Nonnull CacheKeyValue value, long currentTimeNanos, long currentDurationNanos) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        rejectionsWeight = config.meterRegistry().map(reg -> {
            cacheBuilder.recordStats(() -> new CaffeineStatsCounter(reg, CACHE_NAME));
            // legacy gauge (using mb)
            Gauge.builder(METER_CACHE_CAPACITY_MB, "", x -> config.capacityMb()).description("Total capacity of the objects cache in megabytes (x1024), prefer the new " + METER_CACHE_CAPACITY + " metric.").tag("cache", CACHE_NAME).register(reg);
            // new gauges (providing base unit)
            Gauge.builder(METER_CACHE_CAPACITY, "", x -> maxWeight).description("Total capacity of the objects cache in bytes.").tag("cache", CACHE_NAME).baseUnit(BaseUnits.BYTES).register(reg);
            Gauge.builder(METER_CACHE_ADMIT_CAPACITY, "", x -> admitWeight).description("Admitted capacity of the objects cache in bytes.").tag("cache", CACHE_NAME).baseUnit(BaseUnits.BYTES).register(reg);
            Gauge.builder(METER_CACHE_WEIGHT, "", x -> (double) currentWeightReported()).description("Current reported weight of the objects cache in bytes.").tag("cache", CACHE_NAME).baseUnit(BaseUnits.BYTES).register(reg);
            var rejectedWeightSummary = DistributionSummary.builder(METER_CACHE_REJECTED_WEIGHT).description("Weight of of rejected cache-puts in bytes.").tag("cache", CACHE_NAME).baseUnit(BaseUnits.BYTES).register(reg);
            return (IntConsumer) rejectedWeightSummary::record;
        }).orElse(x -> {
        });
        this.cache = cacheBuilder.build();
        var eviction = cache.policy().eviction().orElseThrow();
        weightSupplier = () -> eviction.weightedSize().orElse(0L);
    }

    @VisibleForTesting
    long currentWeightReported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    long rejections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    long admitWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Persist wrap(@Nonnull Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int weigher(CacheKeyValue key, CacheKeyValue ignoredValue) {
        int size = key.heapSize();
        size += CAFFEINE_OBJ_OVERHEAD;
        return size;
    }

    @Override
    @SuppressWarnings("ReferenceEquality")
    public Obj get(@Nonnull String repositoryId, @Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(@Nonnull String repositoryId, @Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    void cachePut(CacheKeyValue key, CacheKeyValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putLocal(@Nonnull String repositoryId, @Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putNegative(@Nonnull String repositoryId, @Nonnull ObjId id, @Nonnull ObjType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@Nonnull String repositoryId, @Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear(@Nonnull String repositoryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ObjId refObjId(String name) {
        return ObjId.objIdFromByteArray(("r:" + name).getBytes(UTF_8));
    }

    @Override
    public void removeReference(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReference(@Nonnull String repositoryId, @Nonnull Reference r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReferenceLocal(@Nonnull String repositoryId, @Nonnull Reference r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putReferenceNegative(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("ReferenceEquality")
    public Reference getReference(@Nonnull String repositoryId, @Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CacheKeyValue cacheKeyForRead(String repositoryId, ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CacheKeyValue cacheKeyValue(String repositoryId, ObjId id, long expiresAtNanosEpoch, boolean enableSoftReferences) {
        return new CacheKeyValue(repositoryId, id, expiresAtNanosEpoch, enableSoftReferences);
    }

    private static CacheKeyValue cacheKeyValue(String repositoryId, ObjId id, long expiresAtNanosEpoch, byte[] serialized, Object object, boolean enableSoftReferences) {
        return new CacheKeyValue(repositoryId, id, expiresAtNanosEpoch, serialized, object, enableSoftReferences);
    }

    /**
     * Class used for both the cache key and cache value including the expiration timestamp. This is
     * (should be) more efficient (think: mono-morphic vs bi-morphic call sizes) and more GC/heap
     * friendly (less object instances) than having different object types.
     */
    static final class CacheKeyValue {

        final String repositoryId;

        // ObjId256 heap size: 40 bytes (assumed, jol)
        final ObjId id;

        // Revisit this field before 2262-04-11T23:47:16.854Z (64-bit signed long overflow) ;) ;)
        final long expiresAtNanosEpoch;

        final byte[] serialized;

        java.lang.ref.Reference<Object> object;

        CacheKeyValue(String repositoryId, ObjId id, boolean enableSoftReferences) {
            this(repositoryId, id, 0L, enableSoftReferences);
        }

        CacheKeyValue(String repositoryId, ObjId id, long expiresAtNanosEpoch, boolean enableSoftReferences) {
            this(repositoryId, id, expiresAtNanosEpoch, null, null, enableSoftReferences);
        }

        CacheKeyValue(String repositoryId, ObjId id, long expiresAtNanosEpoch, byte[] serialized, Object object, boolean enableSoftReferences) {
            this.repositoryId = repositoryId;
            this.id = id;
            this.expiresAtNanosEpoch = expiresAtNanosEpoch;
            this.serialized = serialized;
            this.object = enableSoftReferences ? new SoftReference<>(object, null) : null;
        }

        int heapSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Obj getObj() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Reference getReference() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /*
  org.projectnessie.versioned.storage.cache.CaffeineCacheBackend$CacheKeyValue object internals:
  OFF  SZ                                                       TYPE DESCRIPTION                  VALUE
    0   8                                                            (object header: mark)        0x0000000000000001 (non-biasable; age: 0)
    8   4                                                            (object header: class)       0x010c4800
   12   4                                           java.lang.String CacheKeyValue.repositoryId   null
   16   8                                                       long CacheKeyValue.expiresAt      0
   24   4   org.projectnessie.versioned.storage.common.persist.ObjId CacheKeyValue.id             null
   28   4                                                     byte[] CacheKeyValue.serialized     null
   32   4                                    java.lang.ref.Reference CacheKeyValue.object         null
   36   4                                                            (object alignment gap)
  Instance size: 40 bytes
  Space losses: 0 bytes internal + 4 bytes external = 4 bytes total
  */
    static final int OBJ_SIZE = 40;

    /*
  Array overhead: 16 bytes
  */
    static final int ARRAY_OVERHEAD = 16;

    static final int SOFT_REFERENCE_OVERHEAD = 32;

    /*
  java.lang.String object internals:
  OFF  SZ      TYPE DESCRIPTION               VALUE
    0   8           (object header: mark)     0x0000000000000001 (non-biasable; age: 0)
    8   4           (object header: class)    0x0000e8d8
   12   4       int String.hash               0
   16   1      byte String.coder              0
   17   1   boolean String.hashIsZero         false
   18   2           (alignment/padding gap)
   20   4    byte[] String.value              []
  Instance size: 24 bytes
  Space losses: 2 bytes internal + 0 bytes external = 2 bytes total
  */
    static final int STRING_OBJ_OVERHEAD = 24 + ARRAY_OVERHEAD;

    /*
  Assume an overhead of 2 objects for each entry (java.util.concurrent.ConcurrentHashMap$Node is 32 bytes) in Caffeine.
  */
    static final int CAFFEINE_OBJ_OVERHEAD = 2 * 32;
}
