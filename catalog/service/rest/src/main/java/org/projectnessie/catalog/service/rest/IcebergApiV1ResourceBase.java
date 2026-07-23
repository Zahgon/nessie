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

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.String.format;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.api.v2.params.ParsedReference.parsedReference;
import static org.projectnessie.api.v2.params.ReferenceResolver.resolveReferencePathElement;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.DERIVED_PROPERTIES;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.icebergNewEntityBaseLocation;
import static org.projectnessie.catalog.formats.iceberg.nessie.NessieModelIceberg.typeToEntityName;
import static org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetLocation.setTrustedLocation;
import static org.projectnessie.catalog.service.rest.DecodedPrefix.decodedPrefix;
import static org.projectnessie.catalog.service.rest.NamespaceRef.namespaceRef;
import static org.projectnessie.catalog.service.rest.TableRef.tableRef;
import static org.projectnessie.catalog.service.rest.TimestampParser.timestampToNessie;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Namespace.Empty.EMPTY_NAMESPACE;
import static org.projectnessie.model.Reference.ReferenceType.BRANCH;
import static org.projectnessie.services.authz.ApiContext.apiContext;
import static org.projectnessie.services.impl.RefUtil.toReference;
import static org.projectnessie.versioned.RequestMeta.API_READ;
import static org.projectnessie.versioned.RequestMeta.API_WRITE;
import com.google.common.base.Splitter;
import io.smallrye.mutiny.Uni;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.projectnessie.api.v2.params.ParsedReference;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTableIdentifier;
import org.projectnessie.catalog.formats.iceberg.nessie.CatalogOps;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergCatalogOperation;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergRenameTableRequest;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergUpdateEntityRequest;
import org.projectnessie.catalog.service.api.CatalogCommit;
import org.projectnessie.catalog.service.api.CatalogEntityAlreadyExistsException;
import org.projectnessie.catalog.service.api.SnapshotReqParams;
import org.projectnessie.catalog.service.api.SnapshotResponse;
import org.projectnessie.catalog.service.config.LakehouseConfig;
import org.projectnessie.catalog.service.config.WarehouseConfig;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieContentNotFoundException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.ContentResponse;
import org.projectnessie.model.EntriesResponse;
import org.projectnessie.model.GetMultipleContentsResponse;
import org.projectnessie.model.ImmutableEntriesResponse;
import org.projectnessie.model.ImmutableOperations;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Operation;
import org.projectnessie.model.Operations;
import org.projectnessie.model.Reference;
import org.projectnessie.model.TableReference;
import org.projectnessie.services.authz.AccessContext;
import org.projectnessie.services.authz.ApiContext;
import org.projectnessie.services.authz.Authorizer;
import org.projectnessie.services.config.ServerConfig;
import org.projectnessie.services.impl.ContentApiImpl;
import org.projectnessie.services.impl.TreeApiImpl;
import org.projectnessie.services.spi.ContentService;
import org.projectnessie.services.spi.PagedCountingResponseHandler;
import org.projectnessie.services.spi.TreeService;
import org.projectnessie.versioned.RequestMeta;
import org.projectnessie.versioned.RequestMeta.RequestMetaBuilder;
import org.projectnessie.versioned.VersionStore;

abstract class IcebergApiV1ResourceBase extends AbstractCatalogResource {

    final TreeService treeService;

    final ContentService contentService;

    final ServerConfig serverConfig;

    final LakehouseConfig lakehouseConfig;

    static final ApiContext ICEBERG_V1 = apiContext("Iceberg", 1);

    protected IcebergApiV1ResourceBase(ServerConfig serverConfig, LakehouseConfig lakehouseConfig, VersionStore store, Authorizer authorizer, AccessContext accessContext) {
        this.serverConfig = serverConfig;
        this.lakehouseConfig = lakehouseConfig;
        this.treeService = new TreeApiImpl(serverConfig, store, authorizer, accessContext, ICEBERG_V1);
        this.contentService = new ContentApiImpl(serverConfig, store, authorizer, accessContext, ICEBERG_V1);
    }

    protected Stream<EntriesResponse.Entry> listContent(NamespaceRef namespaceRef, String contentType, String pageToken, Integer pageSize, boolean withContent, Consumer<String> responsePagingToken) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void renameContent(String prefix, IcebergRenameTableRequest renameTableRequest, Content.Type expectedContentType) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NamespaceRef decodeNamespaceRef(String prefix, String encodedNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NamespaceRef decodeNamespaceRef(DecodedPrefix decoded, String encodedNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableRef decodeTableRef(String prefix, String encodedNs, String table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableRef decodeTableRef(String prefix, IcebergTableIdentifier table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TableRef fixupTableRef(String prefix, TableReference tableReference, Namespace ns) {
        DecodedPrefix decoded = decodePrefix(prefix);
        ParsedReference ref = decoded.parsedReference();
        ContentKey contentKey = ContentKey.of(ns, tableReference.getName());
        String tableRef = tableReference.getReference();
        String refName = tableRef != null ? tableRef : ref.name();
        String refHash = ref.hashWithRelativeSpec();
        if (tableReference.hasHash()) {
            refHash = tableReference.getHash();
        } else if (tableReference.hasTimestamp()) {
            refHash = timestampToNessie(tableReference.getTimestamp());
        }
        return tableRef(contentKey, parsedReference(refName, refHash, null), decoded.warehouse());
    }

    public static Namespace decodeNamespace(String encodedNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final char SEPARATOR = '\u001f';

    private static final String DEFAULT_REF_IN_PATH = "-";

    private static final Splitter NAMESPACE_ESCAPED_SPLITTER = Splitter.on(SEPARATOR);

    protected DecodedPrefix decodePrefix(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Branch checkBranch(Reference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Map<String, String> createEntityProperties(Map<String, String> providedProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    WarehouseConfig createEntityCommonOps(TableRef tableRef, Content.Type type, List<IcebergMetadataUpdate> updates) throws NessieNotFoundException, CatalogEntityAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ContentResponse fetchIcebergEntity(TableRef tableRef, Content.Type expectedType, String expectedTypeName, boolean forWrite, boolean notFoundIfWrongType) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Uni<SnapshotResponse> createOrUpdateEntity(TableRef tableRef, IcebergUpdateEntityRequest updateEntityRequest, Content.Type contentType, CatalogOps apiOperation) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
