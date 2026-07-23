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
package org.projectnessie.catalog.service.impl;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.String.format;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.CompletableFuture.completedStage;
import static java.util.stream.Collectors.toCollection;
import static java.util.stream.Collectors.toList;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata.STAGED_PROPERTY;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.NESSIE_COMMIT_ID;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.NESSIE_COMMIT_REF;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.NESSIE_CONTENT_ID;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.icebergMetadataJsonLocation;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.icebergMetadataToContent;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.icebergNewEntityBaseLocation;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.nessieTableSnapshotToIceberg;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.nessieViewSnapshotToIceberg;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.newIcebergTableSnapshot;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.newIcebergViewSnapshot;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.typeToEntityName;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetLocation.setTrustedLocation;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetProperties.setProperties;
import static org.projectnessie.catalog.service.api.NessieSnapshotResponse.nessieSnapshotResponse;
import static org.projectnessie.catalog.service.impl.Util.objIdToNessieId;
import static org.projectnessie.catalog.service.objtypes.EntitySnapshotObj.snapshotObjIdForContent;
import static org.projectnessie.error.ReferenceConflicts.referenceConflicts;
import static org.projectnessie.model.Conflict.conflict;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Content.Type.NAMESPACE;
import static org.projectnessie.versioned.RequestMeta.API_READ;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Nullable;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.catalog.files.api.BackendExceptionMapper;
import org.projectnessie.catalog.files.api.ObjectIO;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergJson;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewMetadata;
import org.projectnessie.catalog.formats.iceberg.nessie.IcebergTableMetadataUpdateState;
import org.projectnessie.catalog.formats.iceberg.nessie.IcebergViewMetadataUpdateState;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCatalogOperation;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AssignUUID;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetLocation;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetProperties;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateRequirement.AssertCreate;
import org.projectnessie.catalog.model.id.NessieId;
import org.projectnessie.catalog.model.ops.CatalogOperation;
import org.projectnessie.catalog.model.snapshot.NessieEntitySnapshot;
import org.projectnessie.catalog.model.snapshot.NessieTableSnapshot;
import org.projectnessie.catalog.model.snapshot.NessieViewSnapshot;
import org.projectnessie.catalog.service.api.CatalogCommit;
import org.projectnessie.catalog.service.api.CatalogEntityAlreadyExistsException;
import org.projectnessie.catalog.service.api.CatalogService;
import org.projectnessie.catalog.service.api.SnapshotReqParams;
import org.projectnessie.catalog.service.api.SnapshotResponse;
import org.projectnessie.catalog.service.config.LakehouseConfig;
import org.projectnessie.catalog.service.config.ServiceConfig;
import org.projectnessie.catalog.service.config.WarehouseConfig;
import org.projectnessie.catalog.service.impl.MultiTableUpdate.SingleTableUpdate;
import org.projectnessie.error.BaseNessieClientServerException;
import org.projectnessie.error.NessieContentNotFoundException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.error.NessieReferenceConflictException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.Conflict;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ContentResponse;
import org.projectnessie.model.GetMultipleContentsResponse;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Reference;
import org.projectnessie.nessie.tasks.api.TasksService;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.ApiContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.impl.ContentApiImpl;
import org.projectnessie.services.impl.TreeApiImpl;
import org.projectnessie.services.spi.ContentService;
import org.projectnessie.services.spi.TreeService;
import org.projectnessie.storage.uri.StorageUri;
import org.projectnessie.versioned.RequestMeta;
import org.projectnessie.versioned.RequestMeta.RequestMetaBuilder;
import org.projectnessie.versioned.VersionStore;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("CdiInjectionPointsInspection")
@RequestScoped
public class CatalogServiceImpl implements CatalogService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CatalogServiceImpl.class);

    @Inject
    ObjectIO objectIO;

    @Inject
    ServerConfig serverConfig;

    @Inject
    LakehouseConfig lakehouseConfig;

    @Inject
    VersionStore versionStore;

    @Inject
    Authorizer authorizer;

    @Inject
    AccessContext accessContext;

    @Inject
    Persist persist;

    @Inject
    TasksService tasksService;

    @Inject
    BackendExceptionMapper backendExceptionMapper;

    @Inject
    ServiceConfig serviceConfig;

    @Inject
    @Named("import-jobs")
    Executor executor;

    TreeService treeService(ApiContext apiContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ContentService contentService(ApiContext apiContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IcebergStuff icebergStuff() {
        return new IcebergStuff(objectIO, persist, tasksService, new EntitySnapshotTaskBehavior(backendExceptionMapper, serviceConfig.effectiveRetryAfterThrottled()), executor);
    }

    @Override
    public Optional<String> validateStorageLocation(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StorageUri locationForEntity(WarehouseConfig warehouse, ContentKey contentKey, Content.Type contentType, ApiContext apiContext, String refName, String hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StorageUri locationForEntity(WarehouseConfig warehouse, ContentKey contentKey, List<ContentKey> keysInOrder, Map<ContentKey, Content> contentsMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Supplier<CompletionStage<SnapshotResponse>>> retrieveSnapshots(SnapshotReqParams reqParams, List<ContentKey> keys, Consumer<Reference> effectiveReferenceConsumer, RequestMeta requestMeta, ApiContext apiContext) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<SnapshotResponse> retrieveSnapshot(SnapshotReqParams reqParams, ContentKey key, @Nullable Content.Type expectedType, RequestMeta requestMeta, ApiContext apiContext) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SnapshotResponse snapshotResponse(ContentKey key, Content content, SnapshotReqParams reqParams, NessieEntitySnapshot<?> snapshot, Reference effectiveReference) {
        if (snapshot instanceof NessieTableSnapshot nessieTableSnapshot) {
            return snapshotTableResponse(key, content, reqParams, nessieTableSnapshot, effectiveReference);
        }
        if (snapshot instanceof NessieViewSnapshot nessieViewSnapshot) {
            return snapshotViewResponse(key, content, reqParams, nessieViewSnapshot, effectiveReference);
        }
        throw new IllegalArgumentException("Unsupported snapshot type " + snapshot.getClass().getSimpleName());
    }

    private SnapshotResponse snapshotTableResponse(ContentKey key, Content content, SnapshotReqParams reqParams, NessieTableSnapshot snapshot, Reference effectiveReference) {
        Object result;
        String fileName;
        switch(reqParams.snapshotFormat()) {
            case NESSIE_SNAPSHOT ->
                {
                    fileName = String.join("/", key.getElements()) + '_' + snapshot.id().idAsString() + ".nessie-metadata.json";
                    result = nessieSnapshotResponse(effectiveReference, snapshot);
                }
            case ICEBERG_TABLE_METADATA ->
                {
                    // Return the snapshot as an Iceberg table-metadata using either the spec-version
                    // given in
                    // the request or the one used when the table-metadata was written.
                    // TODO Does requesting a table-metadata using another spec-version make any sense?
                    // TODO Response should respect the JsonView / spec-version
                    // TODO Add a check that the original table format was Iceberg (not Delta)
                    result = nessieTableSnapshotToIceberg(snapshot, optionalIcebergSpec(reqParams.reqVersion()), metadataPropertiesTweak(snapshot, effectiveReference));
                    fileName = "00000-" + snapshot.id().idAsString() + ".metadata.json";
                }
            default ->
                throw new IllegalArgumentException("Unknown format " + reqParams.snapshotFormat());
        }
        return SnapshotResponse.forEntity(effectiveReference, result, fileName, "application/json", key, content, snapshot);
    }

    private Consumer<Map<String, String>> metadataPropertiesTweak(NessieEntitySnapshot<?> snapshot, Reference effectiveReference) {
        return properties -> {
            properties.put(NESSIE_CONTENT_ID, snapshot.entity().nessieContentId());
            properties.put(NESSIE_COMMIT_ID, effectiveReference.getHash());
            properties.put(NESSIE_COMMIT_REF, effectiveReference.getName());
        };
    }

    private SnapshotResponse snapshotViewResponse(ContentKey key, Content content, SnapshotReqParams reqParams, NessieViewSnapshot snapshot, Reference effectiveReference) {
        Object result;
        String fileName;
        switch(reqParams.snapshotFormat()) {
            case NESSIE_SNAPSHOT ->
                {
                    fileName = String.join("/", key.getElements()) + '_' + snapshot.id().idAsString() + ".nessie-metadata.json";
                    result = nessieSnapshotResponse(effectiveReference, snapshot);
                }
            case ICEBERG_TABLE_METADATA ->
                {
                    // Return the snapshot as an Iceberg table-metadata using either the spec-version
                    // given in
                    // the request or the one used when the table-metadata was written.
                    // TODO Does requesting a table-metadata using another spec-version make any sense?
                    // TODO Response should respect the JsonView / spec-version
                    // TODO Add a check that the original table format was Iceberg (not Delta)
                    result = nessieViewSnapshotToIceberg(snapshot, optionalIcebergSpec(reqParams.reqVersion()), metadataPropertiesTweak(snapshot, effectiveReference));
                    fileName = "00000-" + snapshot.id().idAsString() + ".metadata.json";
                }
            default ->
                throw new IllegalArgumentException("Unknown format " + reqParams.snapshotFormat());
        }
        return SnapshotResponse.forEntity(effectiveReference, result, fileName, "application/json", key, content, snapshot);
    }

    CompletionStage<MultiTableUpdate> commit(ParsedReference reference, CatalogCommit commit, Function<String, CommitMeta> commitMetaBuilder, String apiRequest, ApiContext apiContext) throws BaseNessieClientServerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Stream<SnapshotResponse>> commit(ParsedReference reference, CatalogCommit commit, SnapshotReqParams reqParams, Function<String, CommitMeta> commitMetaBuilder, String apiRequest, ApiContext apiContext) throws BaseNessieClientServerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void verifyIcebergOperation(CatalogOperation op, ParsedReference reference, Content content) throws NessieContentNotFoundException, NessieReferenceConflictException {
        IcebergCatalogOperation icebergOp = (IcebergCatalogOperation) op;
        boolean hasAssertCreate = icebergOp.hasRequirement(AssertCreate.class);
        if (hasAssertCreate && content != null) {
            throw new CatalogEntityAlreadyExistsException(true, op.getType(), op.getKey(), content.getType());
        }
        if (!hasAssertCreate && content == null) {
            throw new NessieContentNotFoundException(op.getKey(), reference.name());
        }
        if (content != null) {
            if (!op.getType().equals(content.getType())) {
                String msg = format("Cannot update %s %s as a %s", typeToEntityName(content.getType()).toLowerCase(Locale.ROOT), op.getKey(), typeToEntityName(op.getType()).toLowerCase(Locale.ROOT));
                throw new NessieReferenceConflictException(referenceConflicts(conflict(Conflict.ConflictType.PAYLOAD_DIFFERS, op.getKey(), msg)), msg, null);
            }
        }
    }

    private CompletionStage<MultiTableUpdate> applyIcebergTableCommitOperation(Branch reference, CatalogOperation op, Content content, MultiTableUpdate multiTableUpdate, CompletionStage<MultiTableUpdate> commitBuilderStage, ApiContext apiContext) {
        // TODO serialize the changes as well, so that we can retrieve those later for content-aware
        //  merges and automatic conflict resolution.
        IcebergCatalogOperation icebergOp = (IcebergCatalogOperation) op;
        String contentId;
        CompletionStage<NessieTableSnapshot> snapshotStage;
        if (content == null) {
            contentId = null;
            String icebergUuid = icebergOp.getSingleUpdateValue(AssignUUID.class, AssignUUID::uuid);
            snapshotStage = completedStage(newIcebergTableSnapshot(icebergUuid));
        } else {
            contentId = content.getId();
            snapshotStage = loadExistingTableSnapshot(content);
        }
        CompletionStage<SingleTableUpdate> contentStage = snapshotStage.thenApply(nessieSnapshot -> {
            if (LOGGER.isTraceEnabled()) {
                LOGGER.trace("Applying {} metadata updates with {} requirements to '{}' against {}@{}", icebergOp.updates().size(), icebergOp.requirements().size(), op.getKey(), reference.getName(), reference.getHash());
            }
            return new IcebergTableMetadataUpdateState(nessieSnapshot, op.getKey(), content != null).checkRequirements(icebergOp.requirements()).applyUpdates(pruneUpdates(reference, icebergOp, content != null, apiContext));
            // TODO handle the case when nothing changed -> do not update
            //  e.g. when adding a schema/spec/order that already exists
        }).thenApply(updateState -> {
            NessieTableSnapshot nessieSnapshot = updateState.snapshot();
            String metadataJsonLocation = icebergMetadataJsonLocation(nessieSnapshot.icebergLocation());
            IcebergTableMetadata icebergMetadata = storeTableSnapshot(metadataJsonLocation, nessieSnapshot, multiTableUpdate);
            Content updated = icebergMetadataToContent(metadataJsonLocation, icebergMetadata, contentId);
            ObjId snapshotId = snapshotObjIdForContent(updated);
            nessieSnapshot = nessieSnapshot.withId(objIdToNessieId(snapshotId));
            SingleTableUpdate singleTableUpdate = new SingleTableUpdate(nessieSnapshot, updated, icebergOp.getKey(), updateState.catalogOps());
            multiTableUpdate.addUpdate(op.getKey(), singleTableUpdate);
            return singleTableUpdate;
        });
        // Form a chain of stages that complete sequentially and populate the commit builder.
        commitBuilderStage = contentStage.thenCombine(commitBuilderStage, (singleTableUpdate, nothing) -> multiTableUpdate);
        return commitBuilderStage;
    }

    private CompletionStage<MultiTableUpdate> applyIcebergViewCommitOperation(Branch reference, CatalogOperation op, Content content, MultiTableUpdate multiTableUpdate, CompletionStage<MultiTableUpdate> commitBuilderStage, ApiContext apiContext) {
        // TODO serialize the changes as well, so that we can retrieve those later for content-aware
        //  merges and automatic conflict resolution.
        IcebergCatalogOperation icebergOp = (IcebergCatalogOperation) op;
        String contentId;
        CompletionStage<NessieViewSnapshot> snapshotStage;
        if (content == null) {
            contentId = null;
            String icebergUuid = icebergOp.getSingleUpdateValue(AssignUUID.class, AssignUUID::uuid);
            snapshotStage = completedStage(newIcebergViewSnapshot(icebergUuid));
        } else {
            contentId = content.getId();
            snapshotStage = loadExistingViewSnapshot(content);
        }
        CompletionStage<SingleTableUpdate> contentStage = snapshotStage.thenApply(nessieSnapshot -> {
            if (LOGGER.isTraceEnabled()) {
                LOGGER.trace("Applying {} metadata updates with {} requirements to '{}' against {}@{}", icebergOp.updates().size(), icebergOp.requirements().size(), op.getKey(), reference.getName(), reference.getHash());
            }
            return new IcebergViewMetadataUpdateState(nessieSnapshot, op.getKey(), content != null).checkRequirements(icebergOp.requirements()).applyUpdates(pruneUpdates(reference, icebergOp, content != null, apiContext));
            // TODO handle the case when nothing changed -> do not update
            //  e.g. when adding a schema/spec/order that already exists
        }).thenApply(updateState -> {
            NessieViewSnapshot nessieSnapshot = updateState.snapshot();
            String metadataJsonLocation = icebergMetadataJsonLocation(nessieSnapshot.icebergLocation());
            IcebergViewMetadata icebergMetadata = storeViewSnapshot(metadataJsonLocation, nessieSnapshot, multiTableUpdate);
            Content updated = icebergMetadataToContent(metadataJsonLocation, icebergMetadata, contentId);
            ObjId snapshotId = snapshotObjIdForContent(updated);
            nessieSnapshot = nessieSnapshot.withId(objIdToNessieId(snapshotId));
            SingleTableUpdate singleTableUpdate = new SingleTableUpdate(nessieSnapshot, updated, icebergOp.getKey(), updateState.catalogOps());
            multiTableUpdate.addUpdate(op.getKey(), singleTableUpdate);
            return singleTableUpdate;
        });
        // Form a chain of stages that complete sequentially and populate the commit builder.
        commitBuilderStage = contentStage.thenCombine(commitBuilderStage, (singleTableUpdate, nothing) -> multiTableUpdate);
        return commitBuilderStage;
    }

    private List<IcebergMetadataUpdate> pruneUpdates(Branch reference, IcebergCatalogOperation op, boolean update, ApiContext apiContext) {
        if (update) {
            return op.updates();
        }
        var prunedUpdates = pruneCreateUpdates(op.updates());
        var location = setLocationForCreate(reference, op, apiContext);
        prunedUpdates.add(setTrustedLocation(location));
        return prunedUpdates;
    }

    @VisibleForTesting
    String setLocationForCreate(Branch reference, IcebergCatalogOperation op, ApiContext apiContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static List<IcebergMetadataUpdate> pruneCreateUpdates(List<IcebergMetadataUpdate> updates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletionStage<NessieTableSnapshot> loadExistingTableSnapshot(Content content) {
        ObjId snapshotId = snapshotObjIdForContent(content);
        return icebergStuff().retrieveIcebergSnapshot(snapshotId, content);
    }

    private CompletionStage<NessieViewSnapshot> loadExistingViewSnapshot(Content content) {
        ObjId snapshotId = snapshotObjIdForContent(content);
        return icebergStuff().retrieveIcebergSnapshot(snapshotId, content);
    }

    private IcebergTableMetadata storeTableSnapshot(String metadataJsonLocation, NessieTableSnapshot snapshot, MultiTableUpdate multiTableUpdate) {
        IcebergTableMetadata tableMetadata = nessieTableSnapshotToIceberg(snapshot, Optional.empty(), p -> {
        });
        return storeSnapshot(metadataJsonLocation, tableMetadata, multiTableUpdate);
    }

    private IcebergViewMetadata storeViewSnapshot(String metadataJsonLocation, NessieViewSnapshot snapshot, MultiTableUpdate multiTableUpdate) {
        IcebergViewMetadata viewMetadata = nessieViewSnapshotToIceberg(snapshot, Optional.empty(), p -> {
        });
        return storeSnapshot(metadataJsonLocation, viewMetadata, multiTableUpdate);
    }

    private <M> M storeSnapshot(String metadataJsonLocation, M metadata, MultiTableUpdate multiTableUpdate) {
        multiTableUpdate.addStoredLocation(metadataJsonLocation);
        try (OutputStream out = objectIO.writeObject(StorageUri.of(metadataJsonLocation))) {
            IcebergJson.objectMapper().writeValue(out, metadata);
        } catch (Exception ex) {
            throw new RuntimeException("Failed to write snapshot to: " + metadataJsonLocation, ex);
        }
        return metadata;
    }

    private static Optional<IcebergSpec> optionalIcebergSpec(OptionalInt specVersion) {
        return specVersion.isPresent() ? Optional.of(IcebergSpec.forVersion(specVersion.getAsInt())) : Optional.empty();
    }
}
