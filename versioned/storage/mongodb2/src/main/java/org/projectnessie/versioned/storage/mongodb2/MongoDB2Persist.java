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
package org.projectnessie.versioned.storage.mongodb2;

import static com.google.common.base.Preconditions.checkArgument;
import static com.mongodb.ErrorCategory.DUPLICATE_KEY;
import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.exists;
import static com.mongodb.client.model.Filters.in;
import static com.mongodb.client.model.Filters.not;
import static com.mongodb.client.model.Updates.set;
import static java.util.Collections.emptyList;
import static java.util.Collections.singleton;
import static java.util.stream.Collectors.toList;
import static org.projectnessie.versioned.storage.common.persist.ObjTypes.objTypeByName;
import static org.projectnessie.versioned.storage.common.persist.Reference.reference;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_OBJ_ID;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_OBJ_REFERENCED;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_OBJ_TYPE;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_OBJ_VALUE;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_OBJ_VERS;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_CREATED_AT;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_DELETED;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_EXTENDED_INFO;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_NAME;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_POINTER;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REFERENCES_PREVIOUS;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.COL_REPO;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.ID_PROPERTY_NAME;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.ID_REPO_PATH;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Serde.binaryToObjId;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Serde.objIdToBinary;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.deserializePreviousPointers;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializeObj;
import static org.projectnessie.versioned.storage.serialize.ProtoSerialization.serializePreviousPointers;
import com.google.common.collect.AbstractIterator;
import com.mongodb.MongoBulkWriteException;
import com.mongodb.MongoException;
import com.mongodb.MongoExecutionTimeoutException;
import com.mongodb.MongoInterruptedException;
import com.mongodb.MongoServerUnavailableException;
import com.mongodb.MongoSocketReadTimeoutException;
import com.mongodb.MongoTimeoutException;
import com.mongodb.MongoWriteException;
import com.mongodb.WriteError;
import com.mongodb.bulk.BulkWriteError;
import com.mongodb.bulk.BulkWriteInsert;
import com.mongodb.bulk.BulkWriteResult;
import com.mongodb.bulk.BulkWriteUpsert;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.InsertOneModel;
import com.mongodb.client.model.ReplaceOneModel;
import com.mongodb.client.model.ReplaceOptions;
import com.mongodb.client.model.UpdateOneModel;
import com.mongodb.client.model.Updates;
import com.mongodb.client.model.WriteModel;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import jakarta.annotation.Nonnull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import org.agrona.collections.Hashing;
import org.agrona.collections.Object2IntHashMap;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.Binary;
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

public class MongoDB2Persist implements Persist {

    private final StoreConfig config;

    private final MongoDB2Backend backend;

    MongoDB2Persist(MongoDB2Backend backend, StoreConfig config) {
        this.config = config;
        this.backend = backend;
    }

    @Nonnull
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public StoreConfig config() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Document idRefDoc(Reference reference) {
        return idRefDoc(reference.name());
    }

    private Document idRefDoc(String name) {
        Document idDoc = new Document();
        idDoc.put(COL_REPO, config.repositoryId());
        idDoc.put(COL_REFERENCES_NAME, name);
        return idDoc;
    }

    private Document idObjDoc(ObjId id) {
        Document idDoc = new Document();
        idDoc.put(COL_REPO, config.repositoryId());
        idDoc.put(COL_OBJ_ID, objIdToBinary(id));
        return idDoc;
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

    private Bson referenceCondition(Reference reference) {
        List<Bson> filters = new ArrayList<>(5);
        filters.add(eq(ID_PROPERTY_NAME, idRefDoc(reference)));
        filters.add(eq(COL_REFERENCES_POINTER, objIdToBinary(reference.pointer())));
        filters.add(eq(COL_REFERENCES_DELETED, reference.deleted()));
        long createdAt = reference.createdAtMicros();
        if (createdAt != 0L) {
            filters.add(eq(COL_REFERENCES_CREATED_AT, createdAt));
        } else {
            filters.add(not(exists(COL_REFERENCES_CREATED_AT)));
        }
        ObjId extendedInfoObj = reference.extendedInfoObj();
        if (extendedInfoObj != null) {
            filters.add(eq(COL_REFERENCES_EXTENDED_INFO, objIdToBinary(extendedInfoObj)));
        } else {
            filters.add(not(exists(COL_REFERENCES_EXTENDED_INFO)));
        }
        return and(filters);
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
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Long refCreatedAt(Document doc) {
        return doc.containsKey(COL_REFERENCES_CREATED_AT) ? doc.getLong(COL_REFERENCES_CREATED_AT) : 0L;
    }

    @Nonnull
    @Override
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    @Override
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Obj> void fetchObjsPage(Obj[] r, List<Document> list, Object2IntHashMap<ObjId> idToIndex, ObjType type, Class<T> typeClass) {
        FindIterable<Document> result;
        try {
            result = backend.objs().find(in(ID_PROPERTY_NAME, list));
        } catch (RuntimeException e) {
            throw unhandledException(e);
        }
        for (Document doc : result) {
            T obj = docToObj(doc, type, typeClass);
            if (obj != null) {
                int idx = idToIndex.getValue(obj.id());
                if (idx != -1) {
                    r[idx] = obj;
                }
            }
        }
    }

    @Override
    public boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void storeObjsUpdateReferenced(Obj[] objs, List<ObjId> updateReferenced) {
        long referenced = config.currentTimeMicros();
        List<UpdateOneModel<Document>> docs = updateReferenced.stream().map(id -> new UpdateOneModel<Document>(eq(ID_PROPERTY_NAME, idObjDoc(id)), Updates.set(COL_OBJ_REFERENCED, referenced))).collect(toList());
        List<WriteModel<Document>> updates = new ArrayList<>(docs);
        while (!updates.isEmpty()) {
            try {
                backend.objs().bulkWrite(updates);
                break;
            } catch (MongoBulkWriteException e) {
                // Handle "insert of already existing objects".
                //
                // MongoDB returns a BulkWriteResult of what _would_ have succeeded. Use that information
                // to retry the bulk write to make progress.
                List<BulkWriteError> errs = e.getWriteErrors();
                for (BulkWriteError err : errs) {
                    throw handleMongoWriteError(e, err);
                }
                BulkWriteResult res = e.getWriteResult();
                updates.clear();
                res.getUpserts().stream().map(MongoDB2Persist::objIdFromBulkWriteUpsert).mapToInt(id -> objIdIndex(objs, id)).mapToObj(docs::get).forEach(updates::add);
            } catch (RuntimeException e) {
                throw unhandledException(e);
            }
        }
    }

    private void storeObjsWrite(Obj[] objs, boolean[] r) throws ObjTooLargeException {
        List<WriteModel<Document>> docs = new ArrayList<>(objs.length);
        long referenced = config.currentTimeMicros();
        for (Obj obj : objs) {
            if (obj != null) {
                docs.add(new InsertOneModel<>(objToDoc(obj, referenced, false)));
            }
        }
        List<WriteModel<Document>> inserts = new ArrayList<>(docs);
        while (!inserts.isEmpty()) {
            try {
                BulkWriteResult res = backend.objs().bulkWrite(inserts);
                for (BulkWriteInsert insert : res.getInserts()) {
                    ObjId id = objIdFromBulkWriteInsert(insert);
                    r[objIdIndex(objs, id)] = true;
                }
                break;
            } catch (MongoBulkWriteException e) {
                // Handle "insert of already existing objects".
                //
                // MongoDB returns a BulkWriteResult of what _would_ have succeeded. Use that information
                // to retry the bulk write to make progress.
                List<BulkWriteError> errs = e.getWriteErrors();
                for (BulkWriteError err : errs) {
                    if (err.getCategory() != DUPLICATE_KEY) {
                        throw handleMongoWriteError(e, err);
                    }
                }
                BulkWriteResult res = e.getWriteResult();
                inserts.clear();
                res.getInserts().stream().map(MongoDB2Persist::objIdFromBulkWriteInsert).mapToInt(id -> objIdIndex(objs, id)).mapToObj(docs::get).forEach(inserts::add);
            } catch (RuntimeException e) {
                throw unhandledException(e);
            }
        }
    }

    private static ObjId objIdFromDoc(Document doc) {
        return binaryToObjId(doc.get(ID_PROPERTY_NAME, Document.class).get(COL_OBJ_ID, Binary.class));
    }

    private static int objIdIndex(Obj[] objs, ObjId id) {
        for (int i = 0; i < objs.length; i++) {
            if (id.equals(objs[i].id())) {
                return i;
            }
        }
        throw new IllegalArgumentException("ObjId " + id + " not in objs");
    }

    private static ObjId objIdFromBulkWriteInsert(BulkWriteInsert insert) {
        return ObjId.objIdFromByteArray(insert.getId().asDocument().getBinary(COL_OBJ_ID).getData());
    }

    private static ObjId objIdFromBulkWriteUpsert(BulkWriteUpsert upsert) {
        return ObjId.objIdFromByteArray(upsert.getId().asDocument().getBinary(COL_OBJ_ID).getData());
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

    private static ReplaceOptions upsertOptions() {
        // A `ReplaceOneModel` with the default replace options (upsert==false) silently does just
        // nothing.
        ReplaceOptions options = new ReplaceOptions();
        options.upsert(true);
        return options;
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

    @Nonnull
    @Override
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Obj> T docToObj(Document doc, ObjType type, Class<T> typeClass) {
        ObjId id = objIdFromDoc(doc);
        return docToObj(id, doc, type, typeClass);
    }

    private <T extends Obj> T docToObj(@Nonnull ObjId id, Document doc, ObjType t, @SuppressWarnings("unused") Class<T> typeClass) {
        if (doc == null) {
            return null;
        }
        ObjType type = objTypeByName(doc.getString(COL_OBJ_TYPE));
        if (t != null && !t.equals(type)) {
            return null;
        }
        Binary bin = doc.get(COL_OBJ_VALUE, Binary.class);
        String versionToken = doc.getString(COL_OBJ_VERS);
        Long referenced = doc.getLong(COL_OBJ_REFERENCED);
        Obj obj = deserializeObj(id, referenced != null ? referenced : -1L, bin.getData(), versionToken);
        @SuppressWarnings("unchecked")
        T r = (T) obj;
        return r;
    }

    private Document objToDoc(@Nonnull Obj obj, long referenced, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        ObjId id = obj.id();
        checkArgument(id != null, "Obj to store must have a non-null ID");
        ObjType type = obj.type();
        Document doc = new Document();
        doc.put(ID_PROPERTY_NAME, idObjDoc(id));
        doc.put(COL_OBJ_TYPE, type.shortName());
        var objReferenced = obj.referenced();
        if (objReferenced != -1L) {
            // -1 is a sentinel for AbstractBasePersistTests.deleteWithReferenced()
            doc.put(COL_OBJ_REFERENCED, referenced);
        }
        UpdateableObj.extractVersionToken(obj).ifPresent(token -> doc.put(COL_OBJ_VERS, token));
        int incrementalIndexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIncrementalIndexSizeLimit();
        int indexSizeLimit = ignoreSoftSizeRestrictions ? Integer.MAX_VALUE : effectiveIndexSegmentSizeLimit();
        byte[] serialized = serializeObj(obj, incrementalIndexSizeLimit, indexSizeLimit, false);
        doc.put(COL_OBJ_VALUE, new Binary(serialized));
        return doc;
    }

    private class ScanAllObjectsIterator extends AbstractIterator<Obj> implements CloseableIterator<Obj> {

        private final MongoCursor<Document> result;

        ScanAllObjectsIterator(Set<ObjType> returnedObjTypes) {
            Bson condition = eq(ID_REPO_PATH, config.repositoryId());
            if (!returnedObjTypes.isEmpty()) {
                List<String> objTypeShortNames = returnedObjTypes.stream().map(ObjType::shortName).collect(toList());
                condition = and(condition, in(COL_OBJ_TYPE, objTypeShortNames));
            }
            try {
                result = backend.objs().find(condition).iterator();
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

    static RuntimeException handleMongoWriteException(MongoWriteException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RuntimeException handleMongoWriteError(MongoException e, WriteError error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
