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
package org.projectnessie.gc.contents;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.MustBeClosed;
import jakarta.validation.constraints.NotNull;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.immutables.value.Value;
import org.projectnessie.gc.contents.spi.PersistenceSpi;
import org.projectnessie.gc.identify.IdentifyLiveContents;

/**
 * Binds information about contents, allows unordered addition of content information and grouped
 * retrieval per content.
 *
 * <p>In particular:
 *
 * <ul>
 *   <li>Retrieval whether a particular content-id is still "live", whether any live Nessie commit
 *       references a particular content-id. This handles the case when a content has been deleted
 *       and its data storage can eventually be completely removed.
 *   <li>Addition of <em>base locations</em> per content-id and retrieval of all known <em>base
 *       locations</em> by content-id.
 *   <li>Inventory of {@link IdentifyLiveContents#identifyLiveContents() identify runs} and
 *       information about the collected contents, storing the collected live content in an
 *       unordered way, retrieval of the collected live content per content-id to {@link
 *       org.projectnessie.gc.expire.Expire} implementations.
 * </ul>
 */
@Value.Immutable
public abstract class LiveContentSetsRepository {

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Builder {

        @CanIgnoreReturnValue
        Builder persistenceSpi(PersistenceSpi persistenceSpi);

        LiveContentSetsRepository build();
    }

    public LiveContentSet getLiveContentSet(UUID id) throws LiveContentSetNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<LiveContentSet> getAllLiveContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public AddContents newAddContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract PersistenceSpi persistenceSpi();

    @Value.Default
    @VisibleForTesting
    Clock clock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    @VisibleForTesting
    Supplier<UUID> idGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
