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
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_CREATE_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_DROP_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.CATALOG_UPDATE_ENTITY;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.META_SET_LOCATION;
import static org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps.META_SET_PROPERTIES;
import static org.projectnessie.error.ContentKeyErrorDetails.contentKeyErrorDetails;
import static org.projectnessie.model.Content.Type.NAMESPACE;
import static org.projectnessie.services.impl.RefUtil.toReference;
import static org.projectnessie.versioned.RequestMeta.API_READ;
import static org.projectnessie.versioned.RequestMeta.API_WRITE;
import static org.projectnessie.versioned.RequestMeta.apiWrite;
import io.smallrye.common.annotation.Blocking;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HEAD;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergNamespace;
import org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCreateNamespaceRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCreateNamespaceResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergGetNamespaceResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergListNamespacesResponse;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateNamespacePropertiesRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateNamespacePropertiesResponse;
import org.projectnessie.catalog.service.config.LakehouseConfig;
import org.projectnessie.catalog.service.config.WarehouseConfig;
import org.projectnessie.catalog.service.rest.IcebergErrorMapper.IcebergEntityKind;
import org.projectnessie.error.NessieContentNotFoundException;
import org.projectnessie.error.NessieNamespaceAlreadyExistsException;
import org.projectnessie.error.NessieNamespaceNotEmptyException;
import org.projectnessie.error.NessieNamespaceNotFoundException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.error.NessieReferenceNotFoundException;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.EntriesResponse;
import org.projectnessie.model.GetMultipleContentsResponse;
import org.projectnessie.model.ImmutableNamespace;
import org.projectnessie.model.ImmutableOperations;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Operation.Delete;
import org.projectnessie.model.Operations;
import org.projectnessie.model.Reference;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.spi.PagedResponseHandler;
import org.projectnessie.storage.uri.StorageUri;
import org.projectnessie.versioned.RequestMeta;
import org.projectnessie.versioned.VersionStore;

/**
 * Handles Iceberg REST API v1 endpoints that are associated with namespaces.
 */
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces({ MediaType.APPLICATION_JSON })
@Path("iceberg")
public class IcebergApiV1NamespaceResource extends IcebergApiV1ResourceBase {

    @Inject
    IcebergErrorMapper errorMapper;

    @SuppressWarnings("unused")
    public IcebergApiV1NamespaceResource() {
        this(null, null, null, null, null);
    }

    @SuppressWarnings("CdiInjectionPointsInspection")
    @Inject
    public IcebergApiV1NamespaceResource(ServerConfig serverConfig, LakehouseConfig lakehouseConfig, VersionStore store, Authorizer authorizer, AccessContext accessContext) {
        super(serverConfig, lakehouseConfig, store, authorizer, accessContext);
    }

    @ServerExceptionMapper
    public Response mapException(Exception ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.createNamespace")
    @POST
    @Path("/v1/{prefix}/namespaces")
    @Blocking
    public IcebergCreateNamespaceResponse createNamespace(@PathParam("prefix") String prefix, @Valid IcebergCreateNamespaceRequest createNamespaceRequest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.dropNamespace")
    @DELETE
    @Path("/v1/{prefix}/namespaces/{namespace}")
    @Blocking
    public void dropNamespace(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.listNamespaces")
    @GET
    @Path("/v1/{prefix}/namespaces")
    @Blocking
    public IcebergListNamespacesResponse listNamespaces(@PathParam("prefix") String prefix, @QueryParam("parent") String parent, @QueryParam("pageToken") String pageToken, @QueryParam("pageSize") Integer pageSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.namespaceExists")
    @HEAD
    @Path("/v1/{prefix}/namespaces/{namespace}")
    @Blocking
    public void namespaceExists(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.loadNamespaceMetadata")
    @GET
    @Path("/v1/{prefix}/namespaces/{namespace}")
    @Blocking
    public IcebergGetNamespaceResponse loadNamespaceMetadata(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Operation(operationId = "iceberg.v1.updateNamespaceProperties")
    @POST
    @Path("/v1/{prefix}/namespaces/{namespace}/properties")
    @Blocking
    public IcebergUpdateNamespacePropertiesResponse updateProperties(@PathParam("prefix") String prefix, @PathParam("namespace") String namespace, @Valid IcebergUpdateNamespacePropertiesRequest updateNamespacePropertiesRequest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
