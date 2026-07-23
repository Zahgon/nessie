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
package org.projectnessie.versioned.storage.cache;

import static com.google.common.base.Preconditions.checkState;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.micrometer.core.instrument.MeterRegistry;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.LongSupplier;
import org.immutables.value.Value;

@Value.Immutable
public interface CacheConfig {

    String INVALID_REFERENCE_NEGATIVE_TTL = "Cache reference-negative-TTL must only be present, if reference-TTL is configured, and must only be positive.";

    String INVALID_REFERENCE_TTL = "Cache reference-TTL must be positive, if present.";

    long capacityMb();

    Optional<MeterRegistry> meterRegistry();

    Optional<Duration> referenceTtl();

    Optional<Duration> referenceNegativeTtl();

    Optional<Boolean> enableSoftReferences();

    double cacheCapacityOvershoot();

    @Value.Default
    default LongSupplier clockNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default Executor executor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Check
    default void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Builder {

        @CanIgnoreReturnValue
        Builder capacityMb(long capacityMb);

        @CanIgnoreReturnValue
        Builder meterRegistry(MeterRegistry meterRegistry);

        @CanIgnoreReturnValue
        Builder referenceTtl(Duration referenceTtl);

        @CanIgnoreReturnValue
        Builder referenceNegativeTtl(Duration referenceNegativeTtl);

        @CanIgnoreReturnValue
        Builder clockNanos(LongSupplier clockNanos);

        @CanIgnoreReturnValue
        Builder enableSoftReferences(boolean enableSoftReferences);

        @CanIgnoreReturnValue
        Builder cacheCapacityOvershoot(double cacheCapacityOvershoot);

        @CanIgnoreReturnValue
        Builder executor(Executor executor);

        CacheConfig build();
    }
}
