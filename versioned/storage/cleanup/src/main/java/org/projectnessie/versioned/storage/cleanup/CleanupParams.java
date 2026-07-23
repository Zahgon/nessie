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
package org.projectnessie.versioned.storage.cleanup;

import static org.projectnessie.versioned.storage.common.logic.InternalRef.REF_REFS;
import static org.projectnessie.versioned.storage.common.logic.InternalRef.REF_REPO;
import static org.projectnessie.versioned.transfer.related.CompositeTransferRelatedObjects.createCompositeTransferRelatedObjects;
import java.util.List;
import java.util.function.IntFunction;
import org.immutables.value.Value;
import org.projectnessie.nessie.immutables.NessieImmutable;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.transfer.related.TransferRelatedObjects;

/**
 * Technically and implementation oriented parameters for Nessie's backend database cleanup,
 * considered for internal use only.
 *
 * <p>Any API or functionality that exposes Nessie's backend database cleanup must provide a
 * functionally oriented way for configuration and generate a {@link CleanupParams} from it.
 */
@NessieImmutable
public interface CleanupParams {

    // Following defaults result in a serialized bloom filter size of about 3000000 bytes.
    long DEFAULT_EXPECTED_OBJ_COUNT = 1_000_000L;

    double DEFAULT_FALSE_POSITIVE_PROBABILITY = 0.00001d;

    double DEFAULT_ALLOWED_FALSE_POSITIVE_PROBABILITY = 0.0001d;

    boolean DEFAULT_ALLOW_DUPLICATE_COMMIT_TRAVERSALS = false;

    int DEFAULT_PENDING_OBJS_BATCH_SIZE = 20;

    int DEFAULT_RECENT_OBJ_IDS_FILTER_SIZE = 100_000;

    static ImmutableCleanupParams.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default long expectedObjCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CleanupParams withIncreasedExpectedObjCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default double falsePositiveProbability() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default double allowedFalsePositiveProbability() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default TransferRelatedObjects relatedObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default boolean allowDuplicateCommitTraversals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int resolveCommitRatePerSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int resolveObjRatePerSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int purgeScanObjRatePerSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int purgeDeleteObjRatePerSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int pendingObjsBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default int recentObjIdsFilterSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default IntFunction<RateLimit> rateLimitFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default List<String> internalReferenceNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Default
    default boolean dryRun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
