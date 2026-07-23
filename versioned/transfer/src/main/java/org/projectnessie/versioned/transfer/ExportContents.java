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
package org.projectnessie.versioned.transfer;

import static java.util.Objects.requireNonNull;
import static org.projectnessie.versioned.VersionStore.KeyRestrictions.NO_KEY_RESTRICTIONS;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.COMMIT;
import static org.projectnessie.versioned.storage.versionstore.TypeMapping.hashToObjId;
import com.google.common.hash.Hasher;
import com.google.common.hash.Hashing;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.nessie.relocated.protobuf.ByteString;
import org.projectnessie.versioned.CommitMetaSerializer;
import org.projectnessie.versioned.ContentResult;
import org.projectnessie.versioned.GetNamedRefsParams;
import org.projectnessie.versioned.KeyEntry;
import org.projectnessie.versioned.ReferenceInfo;
import org.projectnessie.versioned.ReferenceNotFoundException;
import org.projectnessie.versioned.VersionStore;
import org.projectnessie.versioned.paging.PaginationIterator;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Reference;
import org.projectnessie.versioned.storage.versionstore.RefMapping;
import org.projectnessie.versioned.storage.versionstore.TypeMapping;
import org.projectnessie.versioned.store.DefaultStoreWorker;
import org.projectnessie.versioned.transfer.files.ExportFileSupplier;
import org.projectnessie.versioned.transfer.serialize.TransferTypes;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.Commit;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.ExportVersion;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.HeadsAndForks;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.Operation;
import org.projectnessie.versioned.transfer.serialize.TransferTypes.OperationType;
import tools.jackson.core.JacksonException;

/**
 * Creates export artifacts by generating artificial commits from the latest content object values
 * on one particular branch.
 */
final class ExportContents extends ExportCommon {

    private final VersionStore store;

    private ByteString lastCommitId = ObjId.EMPTY_OBJ_ID.asBytes();

    ExportContents(ExportFileSupplier exportFiles, NessieExporter exporter, ExportVersion exportVersion) {
        super(exportFiles, exporter, exportVersion);
        store = exporter.versionStore();
    }

    @Override
    void prepare(ExportContext exportContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> List<T> take(int n, Iterator<T> it) {
        List<T> result = new ArrayList<>(n);
        while (n-- > 0 && it.hasNext()) {
            result.add(it.next());
        }
        return result;
    }

    @SuppressWarnings("UnstableApiUsage")
    @Override
    HeadsAndForks exportCommits(ExportContext exportContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void exportReferences(ExportContext exportContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Operation.Builder putOperationFromCommit(ContentKey key, Content value) {
        return Operation.newBuilder().setOperationType(OperationType.Put).addContentKey(TypeMapping.keyToStoreKey(key).rawString()).setContentId(value.getId()).setPayload(DefaultStoreWorker.payloadForContent(value)).setValue(contentToValue(value));
    }

    private ByteString contentToValue(Content content) {
        try {
            return ByteString.copyFromUtf8(exporter.objectMapper().writeValueAsString(content));
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }
}
