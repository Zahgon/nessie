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

import java.util.Optional;
import org.projectnessie.client.api.AssignBranchBuilder;
import org.projectnessie.client.api.AssignTagBuilder;
import org.projectnessie.client.api.CommitMultipleOperationsBuilder;
import org.projectnessie.client.api.CreateNamespaceBuilder;
import org.projectnessie.client.api.CreateReferenceBuilder;
import org.projectnessie.client.api.DeleteBranchBuilder;
import org.projectnessie.client.api.DeleteNamespaceBuilder;
import org.projectnessie.client.api.DeleteTagBuilder;
import org.projectnessie.client.api.GetAllReferencesBuilder;
import org.projectnessie.client.api.GetCommitLogBuilder;
import org.projectnessie.client.api.GetContentBuilder;
import org.projectnessie.client.api.GetDiffBuilder;
import org.projectnessie.client.api.GetEntriesBuilder;
import org.projectnessie.client.api.GetMultipleNamespacesBuilder;
import org.projectnessie.client.api.GetNamespaceBuilder;
import org.projectnessie.client.api.GetRefLogBuilder;
import org.projectnessie.client.api.GetReferenceBuilder;
import org.projectnessie.client.api.MergeReferenceBuilder;
import org.projectnessie.client.api.NessieApiV1;
import org.projectnessie.client.api.TransplantCommitsBuilder;
import org.projectnessie.client.api.UpdateNamespaceBuilder;
import org.projectnessie.client.http.HttpClient;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.NessieConfiguration;

public final class HttpApiV1 implements NessieApiV1 {

    private final NessieApiClient client;

    public HttpApiV1(NessieApiClient client) {
        this.client = client;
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
    public GetReferenceBuilder getReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CreateReferenceBuilder createReference() {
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
    public AssignTagBuilder assignTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeleteTagBuilder deleteTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AssignBranchBuilder assignBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeleteBranchBuilder deleteBranch() {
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
    @Deprecated
    public GetRefLogBuilder getRefLog() {
        throw new UnsupportedOperationException();
    }

    @Override
    public GetNamespaceBuilder getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetMultipleNamespacesBuilder getMultipleNamespaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CreateNamespaceBuilder createNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeleteNamespaceBuilder deleteNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateNamespaceBuilder updateProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
