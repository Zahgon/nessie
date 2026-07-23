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
package org.projectnessie.services.rest;

import static com.google.common.base.Preconditions.checkArgument;
import static org.projectnessie.api.v2.params.ReferenceResolver.resolveReferencePathElement;
import static org.projectnessie.services.impl.RefUtil.toReference;
import static org.projectnessie.services.rest.RestApiContext.NESSIE_V2;
import static org.projectnessie.services.rest.common.RestCommon.updateCommitMeta;
import static org.projectnessie.services.spi.TreeService.MAX_COMMIT_LOG_ENTRIES;
import static org.projectnessie.versioned.RequestMeta.API_READ;
import static org.projectnessie.versioned.RequestMeta.API_WRITE;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.HttpHeaders;
import java.util.List;
import java.util.Locale;
import org.projectnessie.api.v2.http.HttpTreeApi;
import org.projectnessie.api.v2.params.CommitLogParams;
import org.projectnessie.api.v2.params.DiffParams;
import org.projectnessie.api.v2.params.EntriesParams;
import org.projectnessie.api.v2.params.GetReferenceParams;
import org.projectnessie.api.v2.params.Merge;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.api.v2.params.ReferenceHistoryParams;
import org.projectnessie.api.v2.params.ReferencesParams;
import org.projectnessie.api.v2.params.Transplant;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.CommitResponse;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ContentResponse;
import org.projectnessie.model.DiffResponse;
import org.projectnessie.model.DiffResponse.DiffEntry;
import org.projectnessie.model.EntriesResponse;
import org.projectnessie.model.GetMultipleContentsRequest;
import org.projectnessie.model.GetMultipleContentsResponse;
import org.projectnessie.model.ImmutableCommitMeta;
import org.projectnessie.model.ImmutableDiffResponse;
import org.projectnessie.model.ImmutableEntriesResponse;
import org.projectnessie.model.ImmutableGetMultipleContentsRequest;
import org.projectnessie.model.ImmutableLogResponse;
import org.projectnessie.model.ImmutableOperations;
import org.projectnessie.model.ImmutableReferencesResponse;
import org.projectnessie.model.LogResponse;
import org.projectnessie.model.LogResponse.LogEntry;
import org.projectnessie.model.MergeResponse;
import org.projectnessie.model.Operations;
import org.projectnessie.model.Reference;
import org.projectnessie.model.ReferenceHistoryResponse;
import org.projectnessie.model.ReferencesResponse;
import org.projectnessie.model.SingleReferenceResponse;
import org.projectnessie.model.ser.Views;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.impl.ConfigApiImpl;
import org.projectnessie.services.impl.ContentApiImpl;
import org.projectnessie.services.impl.DiffApiImpl;
import org.projectnessie.services.impl.TreeApiImpl;
import org.projectnessie.services.spi.ConfigService;
import org.projectnessie.services.spi.ContentService;
import org.projectnessie.services.spi.DiffService;
import org.projectnessie.services.spi.PagedCountingResponseHandler;
import org.projectnessie.services.spi.TreeService;
import org.projectnessie.versioned.VersionStore;

/**
 * REST endpoint for the tree-API.
 */
@RequestScoped
@Path("api/v2/trees")
public class RestV2TreeResource implements HttpTreeApi {

    private final ConfigService configService;

    private final TreeService treeService;

    private final ContentService contentService;

    private final DiffService diffService;

    private final HttpHeaders httpHeaders;

    // Mandated by CDI 2.0
    public RestV2TreeResource() {
        this(null, null, null, null, null);
    }

    @Inject
    public RestV2TreeResource(ServerConfig config, VersionStore store, Authorizer authorizer, AccessContext accessContext, HttpHeaders httpHeaders) {
        this.configService = new ConfigApiImpl(config, store, authorizer, accessContext, NESSIE_V2);
        this.treeService = new TreeApiImpl(config, store, authorizer, accessContext, NESSIE_V2);
        this.contentService = new ContentApiImpl(config, store, authorizer, accessContext, NESSIE_V2);
        this.diffService = new DiffApiImpl(config, store, authorizer, accessContext, NESSIE_V2);
        this.httpHeaders = httpHeaders;
    }

    private ParsedReference parseRefPathString(String refPathString) {
        return parseRefPathString(refPathString, Reference.ReferenceType.BRANCH);
    }

    private ParsedReference parseRefPathString(String refPathString, Reference.ReferenceType referenceType) {
        return resolveReferencePathElement(refPathString, referenceType, () -> configService.getConfig().getDefaultBranch());
    }

    private TreeService tree() {
        return treeService;
    }

    private DiffService diff() {
        return diffService;
    }

    private ContentService content() {
        return contentService;
    }

    @JsonView(Views.V2.class)
    @Override
    public ReferencesResponse getAllReferences(ReferencesParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public SingleReferenceResponse createReference(String name, String type, Reference reference) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public SingleReferenceResponse getReferenceByName(GetReferenceParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public ReferenceHistoryResponse getReferenceHistory(ReferenceHistoryParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public EntriesResponse getEntries(String ref, EntriesParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public LogResponse getCommitLog(String ref, CommitLogParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public DiffResponse getDiff(DiffParams params) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public SingleReferenceResponse assignReference(String type, String ref, Reference assignTo) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public SingleReferenceResponse deleteReference(String type, String ref) throws NessieConflictException, NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Reference.ReferenceType parseReferenceType(String type) {
        if (type == null) {
            return null;
        }
        return Reference.ReferenceType.valueOf(type.toUpperCase(Locale.ROOT));
    }

    @JsonView(Views.V2.class)
    @Override
    public ContentResponse getContent(ContentKey key, String ref, boolean withDocumentation, boolean forWrite) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public GetMultipleContentsResponse getSeveralContents(String ref, List<String> keys, boolean withDocumentation, boolean forWrite) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public GetMultipleContentsResponse getMultipleContents(String ref, GetMultipleContentsRequest request, boolean withDocumentation, boolean forWrite) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public MergeResponse transplantCommitsIntoBranch(String branch, Transplant transplant) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public MergeResponse mergeRefIntoBranch(String branch, Merge merge) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonView(Views.V2.class)
    @Override
    public CommitResponse commitMultipleOperations(String branch, Operations operations) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CommitMeta.Builder commitMeta(CommitMeta.Builder commitMeta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
