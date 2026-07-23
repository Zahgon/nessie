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
package org.projectnessie.services.rest;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.services.impl.RefUtil.toReference;
import static org.projectnessie.services.rest.RestApiContext.NESSIE_V1;
import static org.projectnessie.services.spi.TreeService.MAX_COMMIT_LOG_ENTRIES;
import static org.projectnessie.versioned.RequestMeta.API_WRITE;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.projectnessie.api.v1.http.HttpTreeApi;
import org.projectnessie.api.v1.params.BaseMergeTransplant;
import org.projectnessie.api.v1.params.CommitLogParams;
import org.projectnessie.api.v1.params.EntriesParams;
import org.projectnessie.api.v1.params.GetReferenceParams;
import org.projectnessie.api.v1.params.Merge;
import org.projectnessie.api.v1.params.ReferencesParams;
import org.projectnessie.api.v1.params.Transplant;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.EntriesResponse;
import org.projectnessie.model.ImmutableEntriesResponse;
import org.projectnessie.model.ImmutableLogResponse;
import org.projectnessie.model.ImmutableReferencesResponse;
import org.projectnessie.model.LogResponse;
import org.projectnessie.model.LogResponse.LogEntry;
import org.projectnessie.model.MergeResponse;
import org.projectnessie.model.Operations;
import org.projectnessie.model.Reference;
import org.projectnessie.model.ReferencesResponse;
import org.projectnessie.model.ser.Views;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.impl.TreeApiImpl;
import org.projectnessie.services.spi.PagedCountingResponseHandler;
import org.projectnessie.services.spi.TreeService;
import org.projectnessie.versioned.VersionStore;

/**
 * REST endpoint for the tree-API.
 */
@RequestScoped
@Path("api/v1/trees")
public class RestTreeResource implements HttpTreeApi {

    // Cannot extend the TreeApiImplWithAuthz class, because then CDI gets confused
    // about which interface to use - either HttpTreeApi or the plain TreeApi. This can lead
    // to various symptoms: complaints about varying validation-constraints in HttpTreeApi + TreeAPi,
    // empty resources (no REST methods defined) and potentially other.
    private final TreeService treeService;

    // Mandated by CDI 2.0
    public RestTreeResource() {
        this(null, null, null, null);
    }

    @Inject
    public RestTreeResource(ServerConfig config, VersionStore store, Authorizer authorizer, AccessContext accessContext) {
        this.treeService = new TreeApiImpl(config, store, authorizer, accessContext, NESSIE_V1);
    }

    private TreeService resource() {
        return treeService;
    }

    @JsonView(Views.V1.class)
    @Override
    public ReferencesResponse getAllReferences(ReferencesParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public Branch getDefaultBranch() throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public Reference createReference(String sourceRefName, Reference reference) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public Reference getReferenceByName(GetReferenceParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public EntriesResponse getEntries(String refName, EntriesParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public LogResponse getCommitLog(String ref, CommitLogParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public void assignReference(Reference.ReferenceType referenceType, String referenceName, String expectedHash, Reference assignTo) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public void deleteReference(Reference.ReferenceType referenceType, String referenceName, String expectedHash) throws NessieConflictException, NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public MergeResponse transplantCommitsIntoBranch(String branchName, String expectedHash, String message, Transplant transplant) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V1.class)
    @Override
    public MergeResponse mergeRefIntoBranch(String branchName, String expectedHash, Merge merge) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateKeepIndividual(BaseMergeTransplant base, boolean goodValue, String opsName, String supported) {
        @SuppressWarnings("deprecation")
        Boolean keep = base.keepIndividualCommits();
        checkArgument(keep == null || keep == goodValue, "The parameter 'keepIndividualCommits' is deprecated. %s operations only support %s now.", opsName, supported);
    }

    @JsonView(Views.V1.class)
    @Override
    public Branch commitMultipleOperations(String branchName, String expectedHash, Operations operations) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
