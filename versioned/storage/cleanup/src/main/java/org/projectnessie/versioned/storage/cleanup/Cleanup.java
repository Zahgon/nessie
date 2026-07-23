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

import static org.projectnessie.versioned.storage.cleanup.PurgeFilter.ReferencedObjectsPurgeFilter.referencedObjectsPurgeFilter;
import static org.projectnessie.versioned.storage.cleanup.ReferencedObjectsContext.objectsResolverContext;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;

/**
 * Primary point of entry to remove unreferenced objects from Nessie's backend database.
 *
 * <p>Simplified example code flow: <code><pre>
 * var params =
 *   CleanupParams.builder().build();
 * var cleanup =
 *   createCleanup(params);
 *
 * var referencedObjectsContext =
 *   cleanup.buildReferencedObjectsContext(persist,
 *   TimeUnit.MILLISECONDS.toMicros(
 *     Instant.now().minus(3, ChronoUnit.DAYS)
 *       .toEpochMilli()));
 * var referencedObjectsResolver =
 *   cleanup.createReferencedObjectsResolver(referencedObjectsContext);
 *
 * // Must handle MustRestartWithBiggerFilterException
 * var resolveResult =
 *   referencedObjectsResolver.resolve();
 *
 * var purgeObjects =
 *   cleanup.createPurgeObjects(resolveResult.purgeObjectsContext());
 * var purgeResult =
 *   purgeObjects.purge();
 * </pre></code>
 */
public class Cleanup {

    private final CleanupParams cleanupParams;

    private Cleanup(CleanupParams cleanupParams) {
        this.cleanupParams = cleanupParams;
    }

    public static Cleanup createCleanup(CleanupParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReferencedObjectsContext buildReferencedObjectsContext(Persist persist, long maxObjReferencedInMicrosSinceEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReferencedObjectsResolver createReferencedObjectsResolver(ReferencedObjectsContext objectsResolverContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PurgeObjects createPurgeObjects(PurgeObjectsContext purgeObjectsContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CutHistoryParams buildCutHistoryParams(Persist persist, ObjId newRootCommitId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CutHistory createCutHistory(CutHistoryParams context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
