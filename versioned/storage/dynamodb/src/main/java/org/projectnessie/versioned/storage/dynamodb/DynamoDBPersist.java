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
package org.projectnessie.versioned.storage.dynamodb;

import static com.google.common.base.Preconditions.checkArgument;
import static java.util.Collections.emptyList;
import static java.util.Collections.emptyListIterator;
import static java.util.Collections.singleton;
import static java.util.Collections.singletonMap;
import static org.projectnessie.versioned.storage.common.persist.ObjId.objIdFromString;
import static org.projectnessie.versioned.storage.common.persist.ObjTypes.objTypeByName;
import static org.projectnessie.versioned.storage.common.persist.Reference.reference;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBBackend.condition;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBBackend.keyPrefix;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.BATCH_GET_LIMIT;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_OBJ_TYPE;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_OBJ_VERS;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_CONDITION_COMMON;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_CREATED_AT;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_DELETED;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_EXTENDED_INFO;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_POINTER;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.COL_REFERENCES_PREVIOUS;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.CONDITION_STORE_OBJ;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.CONDITION_STORE_REF;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.ITEM_SIZE_LIMIT;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBConstants.KEY_NAME;
import static org.projectnessie.versioned.storage.dynamodb.DynamoDBSerde.attributeToString;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializePreviousPointers;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializePreviousPointers;
import static software.amazon.awssdk.core.SdkBytes.fromByteArray;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromB;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromBool;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromM;
import static software.amazon.awssdk.services.dynamodb.model.AttributeValue.fromS;
import static software.amazon.awssdk.services.dynamodb.model.ComparisonOperator.BEGINS_WITH;
import static software.amazon.awssdk.services.dynamodb.model.ComparisonOperator.IN;
import com.google.common.collect.AbstractIterator;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.agrona.collections.Hashing;
import org.agrona.collections.Object2IntHashMap;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.UnknownOperationResultException;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.CloseableIterator;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Persist;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.dynamodb.serializers.ObjSerializer;
import org.projectnessie.versioned.storage.dynamodb.serializers.ObjSerializers;
import software.amazon.awssdk.awscore.exception.AwsErrorDetails;
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.exception.AbortedException;
import software.amazon.awssdk.core.exception.ApiCallAttemptTimeoutException;
import software.amazon.awssdk.core.exception.ApiCallTimeoutException;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.services.dynamodb.model.AttributeAction;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.AttributeValueUpdate;
import software.amazon.awssdk.services.dynamodb.model.BatchGetItemResponse;
import software.amazon.awssdk.services.dynamodb.model.Condition;
import software.amazon.awssdk.services.dynamodb.model.ConditionalCheckFailedException;
import software.amazon.awssdk.services.dynamodb.model.DeleteItemRequest;
import software.amazon.awssdk.services.dynamodb.model.DynamoDbException;
import software.amazon.awssdk.services.dynamodb.model.ExpectedAttributeValue;
import software.amazon.awssdk.services.dynamodb.model.GetItemResponse;
import software.amazon.awssdk.services.dynamodb.model.KeysAndAttributes;
import software.amazon.awssdk.services.dynamodb.model.ScanResponse;

public class DynamoDBPersist implements Persist {

    private final DynamoDBBackend backend;

    private final StoreConfig config;

    private final String keyPrefix;

    DynamoDBPersist(DynamoDBBackend backend, StoreConfig config) {
        this.backend = backend;
        this.config = config;
        this.keyPrefix = keyPrefix(config.repositoryId());
    }

    @Nonnull
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hardObjectSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference addReference(@Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference markReferenceAsDeleted(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void findReferencesPage(Reference[] r, List<Map<String, AttributeValue>> keys, Object2IntHashMap<String> nameToIndex) {
        Map<String, KeysAndAttributes> requestItems = singletonMap(backend.tableRefs, KeysAndAttributes.builder().keys(keys).build());
        try {
            BatchGetItemResponse response = backend.client().batchGetItem(b -> b.requestItems(requestItems));
            response.responses().get(backend.tableRefs).forEach(item -> {
                String name = item.get(KEY_NAME).s().substring(keyPrefix.length());
                String createdAtStr = attributeToString(item, COL_REFERENCES_CREATED_AT);
                long createdAt = createdAtStr != null ? Long.parseLong(createdAtStr) : 0L;
                Reference reference = reference(name, DynamoDBSerde.attributeToObjId(item, COL_REFERENCES_POINTER), DynamoDBSerde.attributeToBool(item, COL_REFERENCES_DELETED), createdAt, DynamoDBSerde.attributeToObjId(item, COL_REFERENCES_EXTENDED_INFO), attributeToPreviousPointers(item));
                int idx = nameToIndex.getValue(name);
                if (idx >= 0) {
                    r[idx] = reference;
                }
            });
        } catch (RuntimeException e) {
            throw unhandledException(e);
        }
    }

    private List<Reference.PreviousPointer> attributeToPreviousPointers(Map<String, AttributeValue> item) {
        AttributeValue attr = item.get(COL_REFERENCES_PREVIOUS);
        if (attr == null) {
            return emptyList();
        }
        return deserializePreviousPointers(attr.b().asByteArray());
    }

    @Override
    @Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public ObjType fetchObjType(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Obj> void fetchObjsPage(T[] r, List<Map<String, AttributeValue>> keys, Object2IntHashMap<ObjId> idToIndex, ObjType type, Class<T> typeClass) {
        Map<String, KeysAndAttributes> requestItems = singletonMap(backend.tableObjs, KeysAndAttributes.builder().keys(keys).build());
        try {
            BatchGetItemResponse response = backend.client().batchGetItem(b -> b.requestItems(requestItems));
            response.responses().get(backend.tableObjs).forEach(item -> {
                T obj = itemToObj(item, type, typeClass);
                if (obj != null) {
                    int idx = idToIndex.getValue(obj.id());
                    if (idx != -1) {
                        r[idx] = obj;
                    }
                }
            });
        } catch (RuntimeException e) {
            throw unhandledException(e);
        }
    }

    @Nonnull
    @Override
    public boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObj(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjs(@Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObj(@Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteWithReferenced(@Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteConditional(@Nonnull UpdateableObj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, ExpectedAttributeValue> conditionalUpdateExpectedValues(UpdateableObj expected) {
        Map<String, ExpectedAttributeValue> expectedValues = new HashMap<>();
        expectedValues.put(COL_OBJ_TYPE, ExpectedAttributeValue.builder().value(fromS(expected.type().shortName())).build());
        expectedValues.put(COL_OBJ_VERS, ExpectedAttributeValue.builder().value(fromS(expected.versionToken())).build());
        return expectedValues;
    }

    @Nonnull
    @Override
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Obj> T itemToObj(Map<String, AttributeValue> item, ObjType t, @SuppressWarnings("unused") Class<T> typeClass) {
        ObjId id = objIdFromString(item.get(KEY_NAME).s().substring(keyPrefix.length()));
        AttributeValue attributeValue = item.get(COL_OBJ_TYPE);
        ObjType type = objTypeByName(attributeValue.s());
        if (t != null && !t.equals(type)) {
            return null;
        }
        ObjSerializer<?> serializer = ObjSerializers.forType(type);
        Map<String, AttributeValue> inner = item.get(serializer.attributeName()).m();
        String versionToken = attributeToString(item, COL_OBJ_VERS);
        String referencedString = attributeToString(item, COL_OBJ_REFERENCED);
        long referenced = referencedString != null ? Long.parseLong(referencedString) : -1L;
        @SuppressWarnings("unchecked")
        T typed = (T) serializer.fromMap(id, type, referenced, inner, versionToken);
        return typed;
    }

    @Nonnull
    private Map<String, AttributeValue> objToItem(@Nonnull Obj obj, long referenced, ObjId id, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        ObjType type = obj.type();
        ObjSerializer<Obj> serializer = ObjSerializers.forType(type);
        Map<String, AttributeValue> item = new HashMap<>();
        Map<String, AttributeValue> inner = new HashMap<>();
        item.put(KEY_NAME, objKey(id));
        item.put(COL_OBJ_TYPE, fromS(type.shortName()));
        if (obj.referenced() != -1) {
            // -1 is a sentinel for AbstractBasePersistTests.deleteWithReferenced()
            item.put(COL_OBJ_REFERENCED, fromS(Long.toString(referenced)));
        }
        UpdateableObj.extractVersionToken(obj).ifPresent(token -> item.put(COL_OBJ_VERS, fromS(token)));
        int incrementalIndexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIncrementalIndexSizeLimit();
        int indexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIndexSegmentSizeLimit();
        serializer.toMap(obj, inner, incrementalIndexSizeLimit, indexSizeLimit);
        item.put(serializer.attributeName(), fromM(inner));
        return item;
    }

    private static boolean checkItemSizeExceeded(AwsErrorDetails errorDetails) {
        return "DynamoDb".equals(errorDetails.serviceName()) && "ValidationException".equals(errorDetails.errorCode()) && errorDetails.errorMessage().toLowerCase(Locale.ROOT).contains("item size");
    }

    @Nonnull
    private Map<String, AttributeValue> referenceAttributeValues(@Nonnull Reference reference) {
        Map<String, AttributeValue> item = new HashMap<>();
        item.put(KEY_NAME, referenceKey(reference.name()));
        DynamoDBSerde.objIdToAttribute(item, COL_REFERENCES_POINTER, reference.pointer());
        item.put(COL_REFERENCES_DELETED, fromBool(reference.deleted()));
        item.put(COL_REFERENCES_CREATED_AT, referencesCreatedAt(reference));
        DynamoDBSerde.objIdToAttribute(item, COL_REFERENCES_EXTENDED_INFO, reference.extendedInfoObj());
        byte[] previousPointers = serializePreviousPointers(reference.previousPointers());
        if (previousPointers != null) {
            item.put(COL_REFERENCES_PREVIOUS, fromB(fromByteArray(previousPointers)));
        }
        return item;
    }

    private void conditionalReferencePut(@Nonnull Reference reference, Reference expected) {
        String condition = referenceCondition(expected);
        Map<String, AttributeValue> values = referenceConditionAttributes(expected);
        try {
            backend.client().putItem(b -> b.tableName(backend.tableRefs).conditionExpression(condition).expressionAttributeValues(values).item(referenceAttributeValues(reference)));
        } catch (RuntimeException e) {
            throw unhandledException(e);
        }
    }

    private static Map<String, AttributeValue> referenceConditionAttributes(Reference reference) {
        Map<String, AttributeValue> values = new HashMap<>();
        DynamoDBSerde.objIdToAttribute(values, ":pointer", reference.pointer());
        values.put(":deleted", fromBool(reference.deleted()));
        values.put(":createdAt", referencesCreatedAt(reference));
        DynamoDBSerde.objIdToAttribute(values, ":extendedInfo", reference.extendedInfoObj());
        return values;
    }

    private static String referenceCondition(Reference reference) {
        return COL_REFERENCES_CONDITION_COMMON + (reference.createdAtMicros() != 0L ? " AND (" + COL_REFERENCES_CREATED_AT + " = :createdAt)" : " AND attribute_not_exists(" + COL_REFERENCES_CREATED_AT + ")") + (reference.extendedInfoObj() != null ? " AND (" + COL_REFERENCES_EXTENDED_INFO + " = :extendedInfo)" : " AND attribute_not_exists(" + COL_REFERENCES_EXTENDED_INFO + ")");
    }

    private static AttributeValue referencesCreatedAt(Reference reference) {
        long createdAt = reference.createdAtMicros();
        return createdAt == 0L ? null : fromS(Long.toString(createdAt));
    }

    @Nonnull
    private AttributeValue referenceKey(@Nonnull String reference) {
        return fromS(keyPrefix + reference);
    }

    @Nonnull
    private Map<String, AttributeValue> referenceKeyMap(@Nonnull String reference) {
        return singletonMap(KEY_NAME, referenceKey(reference));
    }

    @Nonnull
    private AttributeValue objKey(@Nonnull ObjId id) {
        return fromS(keyPrefix + id);
    }

    @Nonnull
    private Map<String, AttributeValue> objKeyMap(@Nonnull ObjId id) {
        return singletonMap(KEY_NAME, objKey(id));
    }

    private class ScanAllObjectsIterator extends AbstractIterator<Obj> implements CloseableIterator<Obj> {

        private final Iterator<ScanResponse> iter;

        private Iterator<Map<String, AttributeValue>> pageIter = emptyListIterator();

        ScanAllObjectsIterator(Set<ObjType> returnedObjTypes) {
            Map<String, Condition> scanFilter = new HashMap<>();
            scanFilter.put(KEY_NAME, condition(BEGINS_WITH, fromS(keyPrefix)));
            if (!returnedObjTypes.isEmpty()) {
                AttributeValue[] objTypes = returnedObjTypes.stream().map(ObjType::shortName).map(AttributeValue::fromS).toArray(AttributeValue[]::new);
                scanFilter.put(COL_OBJ_TYPE, condition(IN, objTypes));
            }
            try {
                iter = backend.client().scanPaginator(b -> b.tableName(backend.tableObjs).scanFilter(scanFilter)).iterator();
            } catch (RuntimeException e) {
                throw unhandledException(e);
            }
        }

        @Override
        protected Obj computeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static RuntimeException unhandledException(RuntimeException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
