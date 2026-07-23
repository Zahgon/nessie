/*
 * Copyright (C) 2020 Dremio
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
package org.projectnessie.client.rest.v1;

import java.util.Locale;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.projectnessie.api.v1.http.HttpTreeApi;
import org.projectnessie.api.v1.params.CommitLogParams;
import org.projectnessie.api.v1.params.EntriesParams;
import org.projectnessie.api.v1.params.GetReferenceParams;
import org.projectnessie.api.v1.params.Merge;
import org.projectnessie.api.v1.params.ReferencesParams;
import org.projectnessie.api.v1.params.Transplant;
import org.projectnessie.client.http.HttpClient;
import org.projectnessie.client.http.HttpRequest;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.EntriesResponse;
import org.projectnessie.model.FetchOption;
import org.projectnessie.model.LogResponse;
import org.projectnessie.model.MergeResponse;
import org.projectnessie.model.Operations;
import org.projectnessie.model.Reference;
import org.projectnessie.model.ReferencesResponse;

class RestV1TreeClient implements HttpTreeApi {

    private final HttpClient client;

    RestV1TreeClient(HttpClient client) {
        this.client = client;
    }

    @Override
    public ReferencesResponse getAllReferences(ReferencesParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference createReference(String sourceRefName, @NotNull @jakarta.validation.constraints.NotNull Reference reference) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reference getReferenceByName(@NotNull @jakarta.validation.constraints.NotNull GetReferenceParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void assignReference(@NotNull @jakarta.validation.constraints.NotNull Reference.ReferenceType referenceType, @NotNull @jakarta.validation.constraints.NotNull String referenceName, @NotNull @jakarta.validation.constraints.NotNull String expectedHash, @Valid @jakarta.validation.Valid @NotNull @jakarta.validation.constraints.NotNull Reference assignTo) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteReference(@NotNull @jakarta.validation.constraints.NotNull Reference.ReferenceType referenceType, @NotNull @jakarta.validation.constraints.NotNull String referenceName, @NotNull @jakarta.validation.constraints.NotNull String expectedHash) throws NessieConflictException, NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Branch getDefaultBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogResponse getCommitLog(@NotNull @jakarta.validation.constraints.NotNull String ref, @NotNull @jakarta.validation.constraints.NotNull CommitLogParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MergeResponse transplantCommitsIntoBranch(@NotNull @jakarta.validation.constraints.NotNull String branchName, @NotNull @jakarta.validation.constraints.NotNull String expectedHash, String message, @Valid @jakarta.validation.Valid Transplant transplant) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MergeResponse mergeRefIntoBranch(@NotNull @jakarta.validation.constraints.NotNull String branchName, @NotNull @jakarta.validation.constraints.NotNull String expectedHash, @NotNull @jakarta.validation.constraints.NotNull @Valid @jakarta.validation.Valid Merge merge) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntriesResponse getEntries(@NotNull @jakarta.validation.constraints.NotNull String refName, @NotNull @jakarta.validation.constraints.NotNull EntriesParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Branch commitMultipleOperations(String branch, @NotNull @jakarta.validation.constraints.NotNull String expectedHash, @NotNull @jakarta.validation.constraints.NotNull Operations operations) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
