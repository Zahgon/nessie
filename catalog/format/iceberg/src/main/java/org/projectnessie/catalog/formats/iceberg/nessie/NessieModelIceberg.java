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
package org.projectnessie.catalog.formats.iceberg.nessie;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;
import static java.time.Instant.now;
import static java.util.Collections.emptyList;
import static java.util.Collections.emptyMap;
import static java.util.Objects.requireNonNull;
import static java.util.UUID.randomUUID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergNamespace.icebergNamespace;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionField.partitionField;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec.INITIAL_SPEC_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergSchema.INITIAL_COLUMN_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergSchema.INITIAL_SCHEMA_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergSortOrder.INITIAL_SORT_ORDER_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata.INITIAL_PARTITION_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata.NO_SNAPSHOT_ID;
import static org.projectnessie.catalog.formats.iceberg.meta.IcebergViewHistoryEntry.icebergViewHistoryEntry;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.DERIVED_PROPERTIES;
import static org.projectnessie.catalog.formats.iceberg.nessie.IcebergConstants.RESERVED_PROPERTIES;
import static org.projectnessie.catalog.formats.iceberg.nessie.ReuseOrCreate.reuseOrCreate;
import static org.projectnessie.catalog.formats.iceberg.types.IcebergType.TYPE_LIST;
import static org.projectnessie.catalog.formats.iceberg.types.IcebergType.TYPE_MAP;
import static org.projectnessie.catalog.formats.iceberg.types.IcebergType.TYPE_STRUCT;
import static org.projectnessie.catalog.model.id.NessieId.transientNessieId;
import static org.projectnessie.catalog.model.schema.types.NessieType.DEFAULT_TIME_PRECISION;
import static org.projectnessie.catalog.model.snapshot.NessieViewRepresentation.NessieViewSQLRepresentation.nessieViewSQLRepresentation;
import static org.projectnessie.catalog.model.snapshot.TableFormat.ICEBERG;
import static org.projectnessie.catalog.model.statistics.NessiePartitionStatisticsFile.partitionStatisticsFile;
import static org.projectnessie.catalog.model.statistics.NessieStatisticsFile.statisticsFile;
import static org.projectnessie.model.Content.Type.ICEBERG_TABLE;
import static org.projectnessie.model.Content.Type.ICEBERG_VIEW;
import static org.projectnessie.model.Content.Type.NAMESPACE;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.catalog.formats.iceberg.IcebergSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergBlobMetadata;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergHistoryEntry;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergNestedField;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionField;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionSpec;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergPartitionStatisticsFile;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSchema;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSnapshot;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSnapshotLogEntry;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSnapshotRef;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSortField;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergSortOrder;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergStatisticsFile;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTableMetadata;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergTransform;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewMetadata;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewRepresentation;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewRepresentation.IcebergSQLViewRepresentation;
import org.projectnessie.catalog.formats.iceberg.meta.IcebergViewVersion;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddPartitionSpec;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddSchema;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddSnapshot;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AddSortOrder;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.AssignUUID;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.RemoveProperties;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.RemoveSchemas;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetCurrentSchema;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetLocation;
import org.projectnessie.catalog.formats.iceberg.rest.IcebergMetadataUpdate.SetProperties;
import org.projectnessie.catalog.formats.iceberg.types.IcebergDecimalType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergFixedType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergListType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergMapType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergStructType;
import org.projectnessie.catalog.formats.iceberg.types.IcebergType;
import org.projectnessie.catalog.model.NessieTable;
import org.projectnessie.catalog.model.NessieView;
import org.projectnessie.catalog.model.id.NessieId;
import org.projectnessie.catalog.model.schema.NessieField;
import org.projectnessie.catalog.model.schema.NessieFieldTransform;
import org.projectnessie.catalog.model.schema.NessiePartitionDefinition;
import org.projectnessie.catalog.model.schema.NessiePartitionField;
import org.projectnessie.catalog.model.schema.NessieSchema;
import org.projectnessie.catalog.model.schema.NessieSortDefinition;
import org.projectnessie.catalog.model.schema.NessieSortField;
import org.projectnessie.catalog.model.schema.NessieStruct;
import org.projectnessie.catalog.model.schema.types.NessieDecimalTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieFixedTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieListTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieMapTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieStructTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieTimeTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieTimestampTypeSpec;
import org.projectnessie.catalog.model.schema.types.NessieType;
import org.projectnessie.catalog.model.schema.types.NessieTypeSpec;
import org.projectnessie.catalog.model.snapshot.NessieEntitySnapshot;
import org.projectnessie.catalog.model.snapshot.NessieTableSnapshot;
import org.projectnessie.catalog.model.snapshot.NessieViewRepresentation;
import org.projectnessie.catalog.model.snapshot.NessieViewRepresentation.NessieViewSQLRepresentation;
import org.projectnessie.catalog.model.snapshot.NessieViewSnapshot;
import org.projectnessie.catalog.model.snapshot.TableFormat;
import org.projectnessie.catalog.model.statistics.NessieIcebergBlobMetadata;
import org.projectnessie.catalog.model.statistics.NessiePartitionStatisticsFile;
import org.projectnessie.catalog.model.statistics.NessieStatisticsFile;
import org.projectnessie.model.Content;
import org.projectnessie.model.IcebergTable;
import org.projectnessie.model.IcebergView;

public class NessieModelIceberg {

    private NessieModelIceberg() {
    }

    public static IcebergSortOrder nessieSortDefinitionToIceberg(NessieSortDefinition sortDefinition, Function<UUID, NessieField> fieldById) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieSortDefinition icebergSortOrderToNessie(IcebergSortOrder sortOrder, Map<Integer, NessieField> icebergFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergPartitionSpec nessiePartitionDefinitionToIceberg(NessiePartitionDefinition partitionDefinition, Function<UUID, NessieField> fieldById) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IcebergTransform nessieTransformToIceberg(NessieFieldTransform nessieFieldTransform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieFieldTransform icebergTransformToNessie(IcebergTransform icebergTransform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessiePartitionDefinition icebergPartitionSpecToNessie(IcebergPartitionSpec partitionSpec, Map<Integer, NessiePartitionField> icebergPartitionFields, Map<Integer, NessieField> icebergFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergSchema nessieSchemaToIcebergSchema(NessieSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void collectNessieToIcebergFieldMappings(NessieStruct struct, Map<UUID, Integer> idMap) {
        for (NessieField field : struct.fields()) {
            collectNessieToIcebergFieldMappings(field, idMap);
        }
    }

    private static void collectNessieToIcebergFieldMappings(NessieField field, Map<UUID, Integer> idMap) {
        if (field.icebergId() != NessieField.NO_COLUMN_ID) {
            idMap.put(field.id(), field.icebergId());
            var type = field.type();
            if (requireNonNull(type.type()) == NessieType.STRUCT) {
                var structType = (NessieStructTypeSpec) type;
                collectNessieToIcebergFieldMappings(structType.struct(), idMap);
            }
        }
    }

    public static NessieSchema icebergSchemaToNessieSchema(IcebergSchema schema, Map<Integer, NessieField> icebergFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergType nessieTypeToIcebergType(NessieTypeSpec type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static IcebergNestedField nessieFieldToIceberg(NessieField nessieField) {
        return IcebergNestedField.nestedField(nessieField.icebergId(), nessieField.name(), !nessieField.nullable(), nessieTypeToIcebergType(nessieField.type()), nessieField.doc());
    }

    static NessieTypeSpec icebergTypeToNessieType(IcebergType type, Map<Integer, NessieField> icebergFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NessieStruct icebergStructFieldsToNessie(List<IcebergNestedField> fields, String recordName, Map<Integer, NessieField> icebergFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieViewSnapshot icebergViewSnapshotToNessie(NessieId snapshotId, NessieViewSnapshot previous, NessieView view, IcebergViewMetadata iceberg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieTableSnapshot icebergTableSnapshotToNessie(NessieId snapshotId, NessieTableSnapshot previous, NessieTable table, IcebergTableMetadata iceberg, Function<IcebergSnapshot, String> manifestListLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieStatisticsFile icebergStatisticsFileToNessie(IcebergStatisticsFile icebergStatisticsFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessiePartitionStatisticsFile icebergPartitionStatisticsFileToNessie(IcebergPartitionStatisticsFile icebergPartitionStatisticsFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void collectFieldsByNessieId(NessieSchema schema, Map<UUID, NessieField> targetFieldMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void collectFieldsByNessieId(NessieStruct struct, Map<UUID, NessieField> targetFieldMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static Map<Integer, NessieField> collectFieldsByIcebergId(List<NessieSchema> schemas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void collectFieldsByIcebergId(NessieStruct struct, Map<Integer, NessieField> icebergFields) {
        for (NessieField field : struct.fields()) {
            collectFieldsByIcebergId(field, icebergFields);
        }
    }

    private static void collectFieldsByIcebergId(NessieField field, Map<Integer, NessieField> icebergFields) {
        if (field.icebergId() != NessieField.NO_COLUMN_ID) {
            icebergFields.put(field.icebergId(), field);
            var type = field.type();
            if (requireNonNull(type.type()) == NessieType.STRUCT) {
                var structType = (NessieStructTypeSpec) type;
                collectFieldsByIcebergId(structType.struct(), icebergFields);
            }
        }
    }

    private static void collectPartitionFields(NessiePartitionDefinition partitionDefinition, Map<Integer, NessiePartitionField> icebergPartitionFields) {
        for (NessiePartitionField field : partitionDefinition.fields()) {
            if (field.icebergId() != NessiePartitionField.NO_FIELD_ID) {
                icebergPartitionFields.put(field.icebergId(), field);
            }
        }
    }

    static <T> int extractCurrentId(Integer fromTableMetadata, T single, ToIntFunction<T> extractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Iceberg format spec allows the singleton fields {@code schema} referencing the default/current
     * schema, in addition to the lists containing these parts.
     *
     * <p>This function optionally concatenates the singleton to a given list, both parameters are
     * nullable.
     */
    private static <T> Stream<T> partsWithV1DefaultPart(List<T> list, T single, ToIntFunction<T> extractId) {
        // TODO add test(s) for this function
        if (single == null) {
            // no 'single', can short-cut here
            return list != null ? list.stream() : Stream.empty();
        }
        if (list == null || list.isEmpty()) {
            // no/empty 'list', return a singleton
            return Stream.of(single);
        }
        int singleId = extractId.applyAsInt(single);
        for (T t : list) {
            int id = extractId.applyAsInt(t);
            if (id == singleId) {
                // 'single' is in 'list', can short-cut here
                return list.stream();
            }
        }
        return Stream.concat(Stream.of(single), list.stream());
    }

    public static int safeUnbox(Integer value, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long safeUnbox(Long value, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String icebergNewEntityBaseLocation(String baseLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String icebergMetadataJsonLocation(String baseLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieTableSnapshot newIcebergTableSnapshot(String icebergUuid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieViewSnapshot newIcebergViewSnapshot(String icebergUuid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void upgradeFormatVersion(int formatVersion, NessieEntitySnapshot<?> snapshot, NessieEntitySnapshot.Builder<?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergViewRepresentation nessieViewRepresentationToIceberg(NessieViewRepresentation viewRepresentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NessieViewRepresentation icebergViewRepresentationToNessie(IcebergViewRepresentation viewRepresentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergViewMetadata nessieViewSnapshotToIceberg(NessieViewSnapshot nessie, Optional<IcebergSpec> requestedSpecVersion, Consumer<Map<String, String>> viewPropertiesTweak) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergTableMetadata nessieTableSnapshotToIceberg(NessieTableSnapshot nessie, Optional<IcebergSpec> requestedSpecVersion, Consumer<Map<String, String>> tablePropertiesTweak) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void assignUUID(AssignUUID u, NessieEntitySnapshot<?> snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setLocation(SetLocation u, NessieEntitySnapshot.Builder<?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setProperties(SetProperties u, NessieEntitySnapshot<?> snapshot, NessieEntitySnapshot.Builder<?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeProperties(RemoveProperties u, NessieEntitySnapshot<?> snapshot, NessieEntitySnapshot.Builder<?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addSchema(AddSchema u, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeSchemas(RemoveSchemas removeSchemas, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int icebergSchemaMaxFieldId(IcebergSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int icebergSchemaMaxFieldId(IcebergNestedField field, Set<Integer> fieldIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int icebergTypeMaxFieldId(IcebergType type, Set<Integer> fieldIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IcebergSchema icebergInitialSchema(IcebergSchema schema, Map<Integer, Integer> remappedFieldIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static IcebergNestedField icebergInitialSchemaField(IcebergNestedField field, AtomicInteger nextId, Map<Integer, Integer> remappedFieldIds) {
        int newFieldId = nextId.incrementAndGet();
        IcebergNestedField.Builder newField = IcebergNestedField.builder().from(field).id(newFieldId);
        remappedFieldIds.put(field.id(), newFieldId);
        IcebergType type = maybeRemapNested(field.type(), nextId, remappedFieldIds);
        return newField.type(type).build();
    }

    private static IcebergType maybeRemapNested(IcebergType type, AtomicInteger nextId, Map<Integer, Integer> remappedFieldIds) {
        switch(type.type()) {
            case TYPE_STRUCT ->
                {
                    IcebergStructType srcStruct = (IcebergStructType) type;
                    IcebergStructType.Builder struct = IcebergStructType.builder().from(srcStruct).fields(emptyList());
                    for (IcebergNestedField f : srcStruct.fields()) {
                        struct.addField(icebergInitialSchemaField(f, nextId, remappedFieldIds));
                    }
                    type = struct.build();
                }
            case TYPE_LIST ->
                {
                    IcebergListType srcList = (IcebergListType) type;
                    IcebergListType.Builder list = IcebergListType.builder().from(srcList).elementId(nextId.incrementAndGet()).element(maybeRemapNested(srcList.element(), nextId, remappedFieldIds));
                    type = list.build();
                }
            case TYPE_MAP ->
                {
                    IcebergMapType srcMap = (IcebergMapType) type;
                    IcebergMapType.Builder map = IcebergMapType.builder().from(srcMap).keyId(nextId.incrementAndGet()).key(maybeRemapNested(srcMap.key(), nextId, remappedFieldIds)).valueId(nextId.incrementAndGet()).value(maybeRemapNested(srcMap.value(), nextId, remappedFieldIds));
                    type = map.build();
                }
            default ->
                {
                }
        }
        return type;
    }

    public static void addSchema(AddSchema u, IcebergViewMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ReuseOrCreate<IcebergSchema> reuseOrCreateNewSchemaId(IcebergSchema newSchema, NessieEntitySnapshot<?> snapshot) {
        Iterator<IcebergSchema> schemas = snapshot.schemas().stream().map(NessieModelIceberg::nessieSchemaToIcebergSchema).iterator();
        // if the schema already exists, use its id; otherwise use the highest id + 1
        int newSchemaId = snapshot.currentSchemaObject().map(NessieSchema::icebergId).orElse(0);
        while (schemas.hasNext()) {
            IcebergSchema schema = schemas.next();
            if (schema.sameSchema(newSchema)) {
                return reuseOrCreate(schema.schemaId(), schema);
            } else if (schema.schemaId() >= newSchemaId) {
                newSchemaId = schema.schemaId() + 1;
            }
        }
        return reuseOrCreate(newSchemaId);
    }

    public static void setCurrentSchema(SetCurrentSchema setCurrentSchema, int lastAddedSchemaId, NessieEntitySnapshot<?> snapshot, NessieEntitySnapshot.Builder<?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addPartitionSpec(AddPartitionSpec u, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removePartitionSpecs(IcebergMetadataUpdate.RemovePartitionSpecs removePartitionSpecs, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ReuseOrCreate<IcebergPartitionSpec> reuseOrCreateNewSpecId(IcebergPartitionSpec newSpec, NessieTableSnapshot snapshot) {
        var allFields = new HashMap<UUID, NessieField>();
        snapshot.schemas().forEach(schema -> collectFieldsByNessieId(schema, allFields));
        Iterator<IcebergPartitionSpec> specs = snapshot.partitionDefinitions().stream().map(partDef -> NessieModelIceberg.nessiePartitionDefinitionToIceberg(partDef, allFields::get)).iterator();
        // if the spec already exists, use the same ID. otherwise, use 1 more than the highest ID.
        int newSpecId = INITIAL_SPEC_ID;
        while (specs.hasNext()) {
            IcebergPartitionSpec spec = specs.next();
            if (newSpec.compatibleWith(spec)) {
                return reuseOrCreate(spec.specId(), spec);
            } else if (newSpecId <= spec.specId()) {
                newSpecId = spec.specId() + 1;
            }
        }
        return reuseOrCreate(newSpecId);
    }

    public static void setDefaultPartitionSpec(IcebergMetadataUpdate.SetDefaultPartitionSpec setDefaultPartitionSpec, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addSortOrder(AddSortOrder u, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ReuseOrCreate<IcebergSortOrder> reuseOrCreateNewSortOrderId(IcebergSortOrder newOrder, NessieTableSnapshot snapshot) {
        var allFields = new HashMap<UUID, NessieField>();
        snapshot.schemas().forEach(schema -> collectFieldsByNessieId(schema, allFields));
        Iterator<IcebergSortOrder> orders = snapshot.sortDefinitions().stream().map(sortDef -> NessieModelIceberg.nessieSortDefinitionToIceberg(sortDef, allFields::get)).iterator();
        if (newOrder.isUnsorted()) {
            while (orders.hasNext()) {
                if (orders.next().isUnsorted()) {
                    return reuseOrCreate(IcebergSortOrder.unsorted().orderId(), IcebergSortOrder.unsorted());
                }
            }
            return reuseOrCreate(IcebergSortOrder.unsorted().orderId());
        }
        // determine the next order id
        int newOrderId = INITIAL_SORT_ORDER_ID;
        while (orders.hasNext()) {
            IcebergSortOrder order = orders.next();
            if (order.sameOrder(newOrder)) {
                return reuseOrCreate(order.orderId(), order);
            } else if (newOrderId <= order.orderId()) {
                newOrderId = order.orderId() + 1;
            }
        }
        if (newOrderId == 0) {
            if (!newOrder.isUnsorted()) {
                newOrderId = 1;
            }
        } else if (newOrder.isUnsorted()) {
            newOrderId = 0;
        }
        return reuseOrCreate(newOrderId);
    }

    public static void setDefaultSortOrder(IcebergMetadataUpdate.SetDefaultSortOrder setDefaultSortOrder, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addSnapshot(AddSnapshot u, IcebergTableMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addViewVersion(IcebergMetadataUpdate.AddViewVersion addViewVersion, IcebergViewMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setCurrentViewVersion(IcebergMetadataUpdate.SetCurrentViewVersion setCurrentViewVersion, IcebergViewMetadataUpdateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Content icebergMetadataToContent(String metadataJsonLocation, IcebergTableMetadata snapshot, String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Content icebergMetadataToContent(String location, IcebergViewMetadata snapshot, String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String typeToEntityName(Content.Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
