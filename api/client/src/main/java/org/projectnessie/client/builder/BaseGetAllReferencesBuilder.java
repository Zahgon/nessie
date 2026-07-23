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
package org.projectnessie.client.builder;

import java.util.function.BiFunction;
import java.util.stream.Stream;
import org.projectnessie.client.api.GetAllReferencesBuilder;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.FetchOption;
import org.projectnessie.model.Reference;
import org.projectnessie.model.ReferencesResponse;

public abstract class BaseGetAllReferencesBuilder<PARAMS> implements GetAllReferencesBuilder {

    private final BiFunction<PARAMS, String, PARAMS> paramsForPage;

    private String pageToken;

    protected Integer maxRecords;

    protected FetchOption fetchOption;

    protected String filter;

    protected BaseGetAllReferencesBuilder(BiFunction<PARAMS, String, PARAMS> paramsForPage) {
        this.paramsForPage = paramsForPage;
    }

    @Override
    public GetAllReferencesBuilder maxRecords(int maxRecords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetAllReferencesBuilder pageToken(String pageToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetAllReferencesBuilder fetch(FetchOption fetchOption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetAllReferencesBuilder filter(String filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract PARAMS params();

    protected abstract ReferencesResponse get(PARAMS p);

    @Override
    public ReferencesResponse get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Reference> stream() throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
