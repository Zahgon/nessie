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
package org.projectnessie.client.rest.v2;

import java.util.Arrays;
import java.util.Optional;
import org.projectnessie.client.api.AssignBranchBuilder;
import org.projectnessie.client.api.AssignReferenceBuilder;
import org.projectnessie.client.api.AssignTagBuilder;
import org.projectnessie.client.api.CommitMultipleOperationsBuilder;
import org.projectnessie.client.api.CreateReferenceBuilder;
import org.projectnessie.client.api.DeleteBranchBuilder;
import org.projectnessie.client.api.DeleteReferenceBuilder;
import org.projectnessie.client.api.DeleteTagBuilder;
import org.projectnessie.client.api.GetAllReferencesBuilder;
import org.projectnessie.client.api.GetCommitLogBuilder;
import org.projectnessie.client.api.GetContentBuilder;
import org.projectnessie.client.api.GetDiffBuilder;
import org.projectnessie.client.api.GetEntriesBuilder;
import org.projectnessie.client.api.GetReferenceBuilder;
import org.projectnessie.client.api.GetRepositoryConfigBuilder;
import org.projectnessie.client.api.MergeReferenceBuilder;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.client.api.ReferenceHistoryBuilder;
import org.projectnessie.client.api.TransplantCommitsBuilder;
import org.projectnessie.client.api.UpdateRepositoryConfigBuilder;
import org.projectnessie.client.http.HttpClient;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.NessieConfiguration;
import org.projectnessie.model.Reference;
import org.projectnessie.model.SingleReferenceResponse;

public class HttpApiV2 implements NessieApiV2 {

    private final HttpClient client;

    public HttpApiV2(HttpClient client) {
        this.client = client;
    }

    private volatile boolean didGetConfig;

    private volatile boolean isNessieSpec220;

    boolean isNessieSpec220() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String toPathString(ContentKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C> Optional<C> unwrapClient(Class<C> clientType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NessieConfiguration getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Branch getDefaultBranch() throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetContentBuilder getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetAllReferencesBuilder getAllReferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CreateReferenceBuilder createReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetReferenceBuilder getReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceHistoryBuilder referenceHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetEntriesBuilder getEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetCommitLogBuilder getCommitLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public AssignTagBuilder assignTag() {
        return new HttpAssignTag(client);
    }

    @Override
    @Deprecated
    public DeleteTagBuilder deleteTag() {
        return new HttpDeleteTag(client);
    }

    @Override
    @Deprecated
    public AssignBranchBuilder assignBranch() {
        return new HttpAssignBranch(client);
    }

    @Override
    @Deprecated
    public DeleteBranchBuilder deleteBranch() {
        return new HttpDeleteBranch(client);
    }

    @Override
    public AssignReferenceBuilder<Reference> assignReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeleteReferenceBuilder<Reference> deleteReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransplantCommitsBuilder transplantCommitsIntoBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MergeReferenceBuilder mergeRefIntoBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommitMultipleOperationsBuilder commitMultipleOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetDiffBuilder getDiff() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetRepositoryConfigBuilder getRepositoryConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRepositoryConfigBuilder updateRepositoryConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
