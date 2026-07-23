/*
 * Copyright (C) 2024 Dremio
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
package org.projectnessie.catalog.service.rest;

import static java.lang.String.format;
import static java.util.Objects.requireNonNull;
import static java.util.UUID.randomUUID;
import static org.projectnessie.api.v2.params.ParsedReference.parsedReference;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec.unpartitioned;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergSortOrder.unsorted;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableIdentifier.fromNessieContentKey;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata.GC_ENABLED;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_CREATE_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_DROP_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_UPDATE_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.nessieTableSnapshotToIceberg;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.newIcebergTableSnapshot;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddPartitionSpec.addPartitionSpec;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddSchema.addSchema;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddSortOrder.addSortOrder;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AssignUUID.assignUUID;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetCurrentSchema.setCurrentSchema;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetDefaultPartitionSpec.setDefaultPartitionSpec;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetDefaultSortOrder.setDefaultSortOrder;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetProperties.setProperties;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.UpgradeFormatVersion.upgradeFormatVersion;
import static org.projectnessie.catalog.service.files.MetadataUtil.readMetadata;
import static org.projectnessie.catalog.service.rest.TableRef.tableRef;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Reference.ReferenceType.BRANCH;
import static org.projectnessie.versioned.RequestMeta.API_WRITE;
import static org.projectnessie.versioned.RequestMeta.apiWrite;
import com.google.common.collect.Lists;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HEAD;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.ToIntFunction;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergJson;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSortOrder;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata;
import org.projectnessie.catalog.formats.iceberg.metrics.IcebergMetricsReport;
import org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps;
import org.projectnessie.catalog.formats.iceberg.nessie.IcebergTableMetadataUpdateState;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCommitTableResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCreateTableRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCreateTableResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergListTablesResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergLoadCredentialsResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergLoadTableResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergLoadTableResult;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergRegisterTableRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergRenameTableRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateRequirement;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateTableRequest;
import org.projectnessie.catalog.formats.iceberg.rest.ImmutableIcebergLoadCredentialsResponse;
import org.projectnessie.catalog.model.snapshot.NessieEntitySnapshot;
import org.projectnessie.catalog.model.snapshot.NessieTableSnapshot;
import org.projectnessie.catalog.service.api.CatalogEntityAlreadyExistsException;
import org.projectnessie.catalog.service.api.SnapshotReqParams;
import org.projectnessie.catalog.service.api.SnapshotResponse;
import org.projectnessie.catalog.service.config.LakehouseConfig;
import org.projectnessie.catalog.service.config.WarehouseConfig;
import org.projectnessie.catalog.service.rest.IcebergErrorMapper.IcebergEntityKind;
import org.projectnessie.error.NessieContentNotFoundException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.CommitResponse;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ContentResponse;
import org.projectnessie.model.FetchOption;
import org.projectnessie.model.IcebergTable;
import org.projectnessie.model.ImmutableOperations;
import org.projectnessie.model.Operation.Delete;
import org.projectnessie.model.Operation.Put;
import org.projectnessie.model.Operations;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.storage.uri.StorageUri;
import org.projectnessie.versioned.RequestMeta.RequestMetaBuilder;
import org.projectnessie.versioned.VersionStore;

/**
 * Handles Iceberg REST API v1 endpoints that are associated with tables.
 */
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces({ MediaType.APPLICATION_JSON })
@Path("iceberg")
public class IcebergApiV1TableResource extends IcebergApiV1ResourceBase {

    @Inject
    IcebergConfigurer icebergConfigurer;

    @Inject
    IcebergErrorMapper errorMapper;

    @SuppressWarnings("unused")
    public IcebergApiV1TableResource() {
        this(null, null, null, null, null);
    }

    @SuppressWarnings("CdiInjectionPointsInspection")
    @Inject
    public IcebergApiV1TableResource(ServerConfig serverConfig, LakehouseConfig lakehouseConfig, VersionStore store, Authorizer authorizer, AccessContext accessContext) {
        super(serverConfig, lakehouseConfig, store, authorizer, accessContext);
    }

    @ServerExceptionMapper
    public Response mapException(Exception ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.loadTable")
    @GET
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}")
    @Blocking
    public Uni<IcebergLoadTableResponse> loadTable(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table, @QueryParam("snapshots") String snapshots, @HeaderParam("X-Iceberg-Access-Delegation") String dataAccess) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.loadCredentials")
    @GET
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}/credentials")
    @Blocking
    public Uni<IcebergLoadCredentialsResponse> loadCredentials(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table, @HeaderParam("X-Iceberg-Access-Delegation") String dataAccess) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Uni<IcebergLoadTableResponse> loadTable(TableRef tableRef, String prefix, String dataAccess, boolean writeAccessValidated) throws NessieNotFoundException {
        ContentKey key = tableRef.contentKey();
        WarehouseConfig warehouse = lakehouseConfig.catalog().getWarehouse(tableRef.warehouse());
        return snapshotResponse(key, SnapshotReqParams.forSnapshotHttpReq(tableRef.reference(), "iceberg", null), ICEBERG_TABLE, ICEBERG_V1).map(snap -> loadTableResultFromSnapshotResponse(snap, IcebergLoadTableResponse.builder(), warehouse.location(), prefix, key, dataAccess, writeAccessValidated));
    }

    @SuppressWarnings("EmptyCatch")
    private <R extends IcebergLoadTableResult, B extends IcebergLoadTableResult.Builder<R, B>> R loadTableResultFromSnapshotResponse(SnapshotResponse snap, B builder, String warehouseLocation, String prefix, ContentKey contentKey, String dataAccess, boolean writeAccessValidated) {
        IcebergTableMetadata tableMetadata = (IcebergTableMetadata) snap.entityObject().orElseThrow(() -> new IllegalStateException("entity object missing"));
        if (!tableMetadata.properties().containsKey(GC_ENABLED)) {
            tableMetadata = IcebergTableMetadata.builder().from(tableMetadata).putProperty(GC_ENABLED, "false").build();
        }
        IcebergTable content = (IcebergTable) snap.content();
        if (!writeAccessValidated) {
            // Check whether the current user has write access to the table, if that hasn't been already
            // checked by the caller.
            try {
                contentService.getContent(contentKey, snap.effectiveReference().getName(), snap.effectiveReference().getHash(), false, API_WRITE);
                writeAccessValidated = true;
            } catch (Exception ignore) {
            }
        }
        return loadTableResult(content.getMetadataLocation(), snap.nessieSnapshot(), warehouseLocation, tableMetadata, builder, prefix, contentKey, dataAccess, writeAccessValidated);
    }

    private <R extends IcebergLoadTableResult, B extends IcebergLoadTableResult.Builder<R, B>> R loadTableResult(String metadataLocation, NessieEntitySnapshot<?> nessieSnapshot, String warehouseLocation, IcebergTableMetadata tableMetadata, B builder, String prefix, ContentKey contentKey, String dataAccess, boolean writeAccessGranted) {
        IcebergTableConfig config = icebergConfigurer.icebergConfigPerTable(nessieSnapshot, warehouseLocation, tableMetadata, prefix, contentKey, dataAccess, writeAccessGranted);
        // Create a new `IcebergTableMetadata`, if needed.
        IcebergTableMetadata resultMetadata = config.updatedMetadataProperties().map(newProps -> IcebergTableMetadata.builder().from(tableMetadata).properties(newProps).build()).orElse(tableMetadata);
        return builder.metadata(resultMetadata).metadataLocation(metadataLocation).putAllConfig(config.config()).addAllStorageCredentials(config.storageCredentials()).build();
    }

    private ContentResponse fetchIcebergTable(TableRef tableRef, boolean forWrite) throws NessieNotFoundException {
        return fetchIcebergEntity(tableRef, ICEBERG_TABLE, "table", forWrite, false);
    }

    @Operation(operationId = "iceberg.v1.createTable")
    @POST
    @Path("/v1/{prefix}/namespaces/{namespace}/tables")
    @Blocking
    public Uni<IcebergCreateTableResponse> createTable(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @Valid IcebergCreateTableRequest createTableRequest, @HeaderParam("X-Iceberg-Access-Delegation") String dataAccess) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.registerTable")
    @POST
    @Path("/v1/{prefix}/namespaces/{namespace}/register")
    @Blocking
    public Uni<IcebergLoadTableResponse> registerTable(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @Valid IcebergRegisterTableRequest registerTableRequest, @HeaderParam("X-Iceberg-Access-Delegation") String dataAccess) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.dropTable")
    @DELETE
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}")
    @Blocking
    public void dropTable(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table, @QueryParam("purgeRequested") @DefaultValue("false") Boolean purgeRequested) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.listTables")
    @GET
    @Path("/v1/{prefix}/namespaces/{namespace}/tables")
    @Blocking
    public IcebergListTablesResponse listTables(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @QueryParam("pageToken") String pageToken, @QueryParam("pageSize") Integer pageSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @POST
    @Path("/v1/{prefix}/tables/rename")
    @Blocking
    public void renameTable(@PathParam("prefix") String prefix, @Valid @NotNull IcebergRenameTableRequest renameTableRequest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.tableExists")
    @HEAD
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}")
    @Blocking
    public void tableExists(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.tableMetrics")
    @POST
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}/metrics")
    @Blocking
    public void reportMetrics(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table, @Valid @NotNull IcebergMetricsReport reportMetricsRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "UnusedVariable", "unused" })
    private void pushMetrics(TableRef tableRef, IcebergMetricsReport report) {
        // TODO push metrics to "somewhere".
        // TODO note that metrics for "staged tables" are also received, even if those do not yet exist
    }

    @Operation(operationId = "iceberg.v1.updateTable")
    @POST
    @Path("/v1/{prefix}/namespaces/{namespace}/tables/{table}")
    @Blocking
    public Uni<IcebergCommitTableResponse> updateTable(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @PathParam("table") String table, @Valid IcebergUpdateTableRequest commitTableRequest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
