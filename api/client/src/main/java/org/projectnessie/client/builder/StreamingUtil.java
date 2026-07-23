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
package org.projectnessie.client.builder;

import java.util.List;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.projectnessie.client.api.NessieApiV1;
import org.projectnessie.client.api.PagingBuilder;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.PaginatedResponse;

/**
 * Helper and utility methods around streaming of {@link NessieApiV1} et al.
 *
 * <p>Use the functions that return {@link Stream}s in the builders that implement {@link
 * PagingBuilder}.
 */
public final class StreamingUtil {

    private StreamingUtil() {
        // intentionally blank
    }

    @FunctionalInterface
    public interface PageFetcher<R> {

        R fetchPage(String pageToken) throws NessieNotFoundException;
    }

    public static <ENTRY, RESP extends PaginatedResponse> Stream<ENTRY> generateStream(Function<RESP, List<ENTRY>> entriesExtractor, PageFetcher<RESP> pageFetcher) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal helper class to implement continuation token driven paging for a result stream.
     *
     * @param <R> REST result page type
     * @param <E> entry type
     */
    static final class ResultStreamPaginator<R extends PaginatedResponse, E> {

        private final Function<R, List<E>> entriesFromResponse;

        private final PageFetcher<R> fetcher;

        ResultStreamPaginator(Function<R, List<E>> entriesFromResponse, PageFetcher<R> fetcher) {
            this.entriesFromResponse = entriesFromResponse;
            this.fetcher = fetcher;
        }

        Stream<E> generateStream() throws NessieNotFoundException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
