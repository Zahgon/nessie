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
package org.projectnessie.versioned.storage.serialize;

import static java.util.Collections.emptyList;
import static org.projectnessie.versioned.storage.common.indexes.StoreKey.keyFromString;
import static org.projectnessie.versioned.storage.common.objtypes.CommitObj.commitBuilder;
import static org.projectnessie.versioned.storage.common.objtypes.ContentValueObj.contentValue;
import static org.projectnessie.versioned.storage.common.objtypes.IndexObj.index;
import static org.projectnessie.versioned.storage.common.objtypes.IndexSegmentsObj.indexSegments;
import static org.projectnessie.versioned.storage.common.objtypes.IndexStripe.indexStripe;
import static org.projectnessie.versioned.storage.common.objtypes.RefObj.ref;
import static org.projectnessie.versioned.storage.common.objtypes.StringObj.stringData;
import static org.projectnessie.versioned.storage.common.objtypes.TagObj.tag;
import static org.projectnessie.versioned.storage.common.objtypes.UniqueIdObj.uniqueId;
import static org.projectnessie.versioned.storage.common.persist.ObjTypes.objTypeByName;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.nessie.relocated.protobuf.InvalidProtocolBufferException;
import org.projectnessie.nessie.relocated.protobuf.Parser;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.objtypes.CommitHeaders;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.objtypes.CommitType;
import org.projectnessie.versioned.storage.common.objtypes.Compression;
import org.projectnessie.versioned.storage.common.objtypes.ContentValueObj;
import org.projectnessie.versioned.storage.common.objtypes.IndexObj;
import org.projectnessie.versioned.storage.common.objtypes.IndexSegmentsObj;
import org.projectnessie.versioned.storage.common.objtypes.IndexStripe;
import org.projectnessie.versioned.storage.common.objtypes.RefObj;
import org.projectnessie.versioned.storage.common.objtypes.StandardObjType;
import org.projectnessie.versioned.storage.common.objtypes.StringObj;
import org.projectnessie.versioned.storage.common.objtypes.TagObj;
import org.projectnessie.versioned.storage.common.objtypes.UniqueIdObj;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.ImmutableReference;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.common.proto.StorageTypes;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.CommitProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.CommitTypeProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.CompressionProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.ContentValueProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.CustomProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.HeaderEntry;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.IndexProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.IndexSegmentsProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.ObjProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.RefProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.ReferenceProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.StringProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.Stripe;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.TagProto;
import org.projectnessie.versioned.storage.common.proto.StorageTypes.UniqueIdProto;

public final class ProtoSerialization {

    private ProtoSerialization() {
    }

    public static byte[] serializeReference(Reference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reference deserializeReference(byte[] reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] serializePreviousPointers(List<Reference.PreviousPointer> previousPointers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("MixedMutabilityReturnType")
    public static List<Reference.PreviousPointer> deserializePreviousPointers(byte[] previousPointers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteString serializeObjId(ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjId deserializeObjId(ByteString bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeObjIds(List<ObjId> ids, Consumer<ByteString> receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deserializeObjIds(List<ByteString> bytes, Consumer<ObjId> receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ObjId> deserializeObjIds(List<ByteString> predecessorsList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] serializeObj(Obj obj, int incrementalIndexSizeLimit, int indexSizeLimit, boolean includeVersionToken) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Obj deserializeObj(ObjId id, long referenced, ByteBuffer serialized, String versionToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Obj deserializeObj(ObjId id, long referenced, byte[] serialized, String versionToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Obj deserializeObjProto(ObjId id, long referenced, ObjProto obj, String versionToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CommitObj deserializeCommit(ObjId id, long referenced, CommitProto commit) {
        CommitObj.Builder b = commitBuilder().id(id).referenced(referenced).created(commit.getCreated()).seq(commit.getSeq()).message(commit.getMessage()).incrementalIndex(commit.getIncrementalIndex()).incompleteIndex(commit.getIncompleteIndex()).commitType(CommitType.valueOf(commit.getCommitType().name()));
        deserializeObjIds(commit.getTailList(), b::addTail);
        deserializeObjIds(commit.getSecondaryParentsList(), b::addSecondaryParents);
        CommitHeaders.Builder h = CommitHeaders.newCommitHeaders();
        for (HeaderEntry e : commit.getHeadersList()) {
            for (String v : e.getValuesList()) {
                h.add(e.getName(), v);
            }
        }
        b.headers(h.build());
        if (commit.hasReferenceIndex()) {
            b.referenceIndex(deserializeObjId(commit.getReferenceIndex()));
        }
        for (Stripe s : commit.getReferenceIndexStripesList()) {
            b.addReferenceIndexStripes(indexStripe(keyFromString(s.getFirstKey()), keyFromString(s.getLastKey()), deserializeObjId(s.getSegment())));
        }
        return b.build();
    }

    private static CommitProto.Builder serializeCommit(CommitObj obj, int indexSizeLimit) throws ObjTooLargeException {
        CommitProto.Builder b = CommitProto.newBuilder().setCreated(obj.created()).setSeq(obj.seq()).setMessage(obj.message()).setIncrementalIndex(verifySize(obj.incrementalIndex(), indexSizeLimit)).setIncompleteIndex(obj.incompleteIndex()).setCommitType(CommitTypeProto.valueOf(obj.commitType().name()));
        serializeObjIds(obj.tail(), b::addTail);
        serializeObjIds(obj.secondaryParents(), b::addSecondaryParents);
        for (String h : obj.headers().keySet()) {
            b.addHeaders(HeaderEntry.newBuilder().setName(h).addAllValues(obj.headers().getAll(h)));
        }
        ObjId referenceIndexId = obj.referenceIndex();
        if (referenceIndexId != null) {
            b.setReferenceIndex(serializeObjId(referenceIndexId));
        }
        for (IndexStripe indexStripe : obj.referenceIndexStripes()) {
            b.addReferenceIndexStripes(Stripe.newBuilder().setFirstKey(indexStripe.firstKey().rawString()).setLastKey(indexStripe.lastKey().rawString()).setSegment(serializeObjId(indexStripe.segment())));
        }
        return b;
    }

    private static ByteString verifySize(ByteString index, int indexSizeLimit) throws ObjTooLargeException {
        int size = index.size();
        if (size > indexSizeLimit) {
            throw new ObjTooLargeException(size, indexSizeLimit);
        }
        return index;
    }

    private static ContentValueObj deserializeContentValue(ObjId id, long referenced, ContentValueProto contentValue) {
        return contentValue(id, referenced, contentValue.getContentId(), contentValue.getPayload(), contentValue.getData());
    }

    private static ContentValueProto.Builder serializeContentValue(ContentValueObj obj) {
        return ContentValueProto.newBuilder().setContentId(obj.contentId()).setPayload(obj.payload()).setData(obj.data());
    }

    private static RefObj deserializeRef(ObjId id, long referenced, RefProto ref) {
        return ref(id, referenced, ref.getName(), deserializeObjId(ref.getInitialPointer()), ref.getCreatedAtMicros(), deserializeObjId(ref.getExtendedInfoObj()));
    }

    private static RefProto.Builder serializeRef(RefObj obj) {
        RefProto.Builder refBuilder = RefProto.newBuilder().setName(obj.name()).setCreatedAtMicros(obj.createdAtMicros()).setInitialPointer(serializeObjId(obj.initialPointer()));
        ObjId extendedInfoObj = obj.extendedInfoObj();
        if (extendedInfoObj != null) {
            refBuilder.setExtendedInfoObj(serializeObjId(extendedInfoObj));
        }
        return refBuilder;
    }

    private static IndexSegmentsObj deserializeIndexSegments(ObjId id, long referenced, IndexSegmentsProto indexSegments) {
        List<IndexStripe> stripes = new ArrayList<>(indexSegments.getStripesCount());
        for (Stripe s : indexSegments.getStripesList()) {
            stripes.add(indexStripe(keyFromString(s.getFirstKey()), keyFromString(s.getLastKey()), deserializeObjId(s.getSegment())));
        }
        return indexSegments(id, referenced, stripes);
    }

    private static IndexSegmentsProto.Builder serializeIndexSegments(IndexSegmentsObj obj) {
        IndexSegmentsProto.Builder b = IndexSegmentsProto.newBuilder();
        for (IndexStripe indexStripe : obj.stripes()) {
            b.addStripes(Stripe.newBuilder().setFirstKey(indexStripe.firstKey().rawString()).setLastKey(indexStripe.lastKey().rawString()).setSegment(serializeObjId(indexStripe.segment())));
        }
        return b;
    }

    private static IndexObj deserializeIndex(ObjId id, long referenced, IndexProto index) {
        return index(id, referenced, index.getIndex());
    }

    private static IndexProto.Builder serializeIndex(IndexObj obj, int indexSizeLimit) throws ObjTooLargeException {
        return IndexProto.newBuilder().setIndex(verifySize(obj.index(), indexSizeLimit));
    }

    private static StringObj deserializeStringData(ObjId id, long referenced, StringProto stringData) {
        return stringData(id, referenced, stringData.getContentType(), Compression.valueOf(stringData.getCompression().name()), stringData.hasFilename() ? stringData.getFilename() : null, deserializeObjIds(stringData.getPredecessorsList()), stringData.getText());
    }

    private static StringProto.Builder serializeStringData(StringObj obj) {
        StringProto.Builder b = StringProto.newBuilder().setCompression(CompressionProto.valueOf(obj.compression().name())).setContentType(obj.contentType()).setText(obj.text());
        if (obj.filename() != null) {
            b.setFilename(obj.filename());
        }
        serializeObjIds(obj.predecessors(), b::addPredecessors);
        return b;
    }

    private static TagObj deserializeTag(ObjId id, long referenced, TagProto tag) {
        CommitHeaders tagHeaders = null;
        if (tag.getHeadersCount() > 0) {
            CommitHeaders.Builder h = CommitHeaders.newCommitHeaders();
            for (HeaderEntry e : tag.getHeadersList()) {
                for (String v : e.getValuesList()) {
                    h.add(e.getName(), v);
                }
            }
            tagHeaders = h.build();
        }
        String message = tag.hasMessage() ? tag.getMessage() : null;
        ByteString signature = tag.hasSignature() ? tag.getSignature() : null;
        return tag(id, referenced, message, tagHeaders, signature);
    }

    private static TagProto.Builder serializeTag(TagObj obj) {
        TagProto.Builder tag = TagProto.newBuilder();
        if (obj.message() != null) {
            tag.setMessage(obj.message());
        }
        if (obj.signature() != null) {
            tag.setSignature(obj.signature());
        }
        CommitHeaders headers = obj.headers();
        if (headers != null) {
            for (String h : headers.keySet()) {
                tag.addHeaders(HeaderEntry.newBuilder().setName(h).addAllValues(headers.getAll(h)));
            }
        }
        return tag;
    }

    private static UniqueIdObj deserializeUniqueId(ObjId id, long referenced, UniqueIdProto uniqueId) {
        return uniqueId(id, referenced, uniqueId.getSpace(), uniqueId.getValue());
    }

    private static UniqueIdProto.Builder serializeUniqueId(UniqueIdObj obj) {
        return UniqueIdProto.newBuilder().setSpace(obj.space()).setValue(obj.value());
    }

    private static Obj deserializeCustom(ObjId id, long referenced, CustomProto custom, String versionToken) {
        ObjType type = objTypeByName(custom.getObjType());
        if (versionToken == null && custom.hasVersionToken()) {
            // versionToken is set when reading objects from the database, but cache-deserialization has
            // the versionToken in the object
            versionToken = custom.getVersionToken();
        }
        return SmileSerialization.deserializeObj(id, versionToken, custom.getData().toByteArray(), type, referenced, custom.getCompression().name());
    }

    private static CustomProto.Builder serializeCustom(Obj obj, boolean includeVersionToken) {
        CustomProto.Builder builder = CustomProto.newBuilder().setObjType(obj.type().shortName());
        if (includeVersionToken) {
            UpdateableObj.extractVersionToken(obj).ifPresent(builder::setVersionToken);
        }
        byte[] bytes = SmileSerialization.serializeObj(obj, compression -> builder.setCompression(CompressionProto.valueOf(compression.name())));
        builder.setData(ByteString.copyFrom(bytes));
        return builder;
    }
}
