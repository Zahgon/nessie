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

import com.google.errorprone.annotations.MustBeClosed;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.Collection;
import java.util.UUID;
import java.util.stream.Stream;
import org.immutables.value.Value;
import org.projectnessie.gc.contents.spi.PersistenceSpi;
import org.projectnessie.gc.files.DeleteResult;
import org.projectnessie.gc.files.DeleteSummary;
import org.projectnessie.gc.files.FileDeleter;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.gc.identify.IdentifyLiveContents;
import org.projectnessie.storage.uri.StorageUri;

/**
 * Represents a set of identified live contents from an {@link
 * IdentifyLiveContents#identifyLiveContents() identify-live-contents run}.
 */
@Value.Immutable
public abstract class LiveContentSet {

    public static ImmutableLiveContentSet.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImmutableLiveContentSet.Builder unbuild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract PersistenceSpi persistenceSpi();

    public abstract UUID id();

    public abstract Instant created();

    @Nullable
    public abstract Instant identifyCompleted();

    @Nullable
    public abstract Instant expiryStarted();

    @Nullable
    public abstract Instant expiryCompleted();

    public abstract Status status();

    @Nullable
    public abstract String errorMessage();

    public void delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long fetchDistinctContentIdCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<String> fetchContentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<ContentReference> fetchContentReferences(@NotNull String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void associateBaseLocations(String contentId, Collection<StorageUri> baseLocations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<StorageUri> fetchAllBaseLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<StorageUri> fetchBaseLocations(@NotNull String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LiveContentSet startExpireContents(@NotNull Instant started) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LiveContentSet finishedExpireContents(@NotNull Instant finished, @Nullable Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long addFileDeletions(Stream<FileReference> files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @MustBeClosed
    public Stream<FileReference> fetchFileDeletions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FileDeleter fileDeleter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Status {

        IDENTIFY_IN_PROGRESS,
        IDENTIFY_SUCCESS,
        IDENTIFY_FAILED,
        EXPIRY_IN_PROGRESS,
        EXPIRY_SUCCESS,
        EXPIRY_FAILED
    }
}
