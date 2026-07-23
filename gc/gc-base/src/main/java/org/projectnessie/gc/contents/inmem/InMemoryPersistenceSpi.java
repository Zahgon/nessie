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
package org.projectnessie.gc.contents.inmem;

import static com.google.common.base.Throwables.getStackTraceAsString;
import static java.util.Collections.emptySet;
import com.google.common.base.Preconditions;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import org.projectnessie.gc.contents.ContentReference;
import org.projectnessie.gc.contents.ImmutableLiveContentSet;
import org.projectnessie.gc.contents.LiveContentSet;
import org.projectnessie.gc.contents.LiveContentSet.Status;
import org.projectnessie.gc.contents.LiveContentSetNotFoundException;
import org.projectnessie.gc.contents.spi.PersistenceSpi;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.storage.uri.StorageUri;

/**
 * A <em>non-production</em> {@link PersistenceSpi} implementation that keeps all information in
 * memory.
 */
public class InMemoryPersistenceSpi implements PersistenceSpi {

    private final Map<UUID, InMemoryLiveContentSet> liveContentSets = new ConcurrentHashMap<>();

    static final class InMemoryLiveContentSet {

        /**
         * Map of content-ID to set of content-references.
         */
        final Map<String, Set<ContentReference>> contents = new ConcurrentHashMap<>();

        final Map<String, Collection<StorageUri>> baseLocations = new ConcurrentHashMap<>();

        final AtomicReference<LiveContentSet> liveContentSet;

        final Set<FileReference> fileDeletions = new HashSet<>();

        InMemoryLiveContentSet(LiveContentSet liveContentSet) {
            this.liveContentSet = new AtomicReference<>(liveContentSet);
        }
    }

    @Override
    public long addIdentifiedLiveContent(@NotNull UUID liveSetId, @NotNull Stream<ContentReference> contentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startIdentifyLiveContents(@NotNull UUID liveSetId, @NotNull Instant created) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finishedIdentifyLiveContents(@NotNull UUID liveSetId, @NotNull Instant finished, @Nullable Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LiveContentSet startExpireContents(@NotNull UUID liveSetId, @NotNull Instant started) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LiveContentSet finishedExpireContents(@NotNull UUID liveSetId, @NotNull Instant finished, @Nullable Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LiveContentSet getLiveContentSet(@NotNull UUID liveSetId) throws LiveContentSetNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long fetchDistinctContentIdCount(@NotNull UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<String> fetchContentIds(@NotNull UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<ContentReference> fetchContentReferences(@NotNull UUID liveSetId, @NotNull String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void associateBaseLocations(UUID liveSetId, String contentId, Collection<StorageUri> baseLocations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<StorageUri> fetchBaseLocations(UUID liveSetId, String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<StorageUri> fetchAllBaseLocations(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private InMemoryLiveContentSet get(UUID liveSetId) {
        InMemoryLiveContentSet lcs = liveContentSets.get(liveSetId);
        if (lcs == null) {
            throw new IllegalStateException(new LiveContentSetNotFoundException(liveSetId));
        }
        return lcs;
    }

    private Optional<InMemoryLiveContentSet> getOptional(UUID liveSetId) {
        return Optional.ofNullable(liveContentSets.get(liveSetId));
    }

    @Override
    public void deleteLiveContentSet(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<LiveContentSet> getAllLiveContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long addFileDeletions(UUID liveSetId, Stream<FileReference> files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<FileReference> fetchFileDeletions(UUID liveSetId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static InMemoryLiveContentSet assertStatus(InMemoryLiveContentSet current, Status valid) {
        assertStatus(current.liveContentSet.get(), valid);
        return current;
    }

    private static LiveContentSet assertStatus(LiveContentSet current, Status valid) {
        Preconditions.checkState(current.status() == valid, "Expected current status of %s, but is %s", valid, current.status());
        return current;
    }
}
