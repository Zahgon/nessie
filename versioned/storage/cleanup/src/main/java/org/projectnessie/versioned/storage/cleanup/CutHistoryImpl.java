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

import static com.google.common.base.Preconditions.checkState;
import static org.projectnessie.versioned.storage.cleanup.ImmutableCutHistoryScanResult.Builder;
import static org.projectnessie.versioned.storage.common.logic.Logics.commitLogic;
import static org.projectnessie.versioned.storage.common.objtypes.StandardObjType.COMMIT;
import static org.projectnessie.versioned.storage.common.persist.ObjId.EMPTY_OBJ_ID;
import java.util.Collections;
import java.util.List;
import java.util.function.IntFunction;
import org.projectnessie.versioned.storage.common.objtypes.CommitObj;
import org.projectnessie.versioned.storage.common.persist.CloseableIterator;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.Persist;

public class CutHistoryImpl implements CutHistory {

    private final CutHistoryParams context;

    private final RateLimit scanRateLimiter;

    public CutHistoryImpl(CutHistoryParams context, IntFunction<RateLimit> rateLimitIntFunction) {
        this.context = context;
        this.scanRateLimiter = rateLimitIntFunction.apply(context.scanObjRatePerSecond());
    }

    @Override
    public CutHistoryScanResult identifyAffectedCommits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CutHistoryResult cutHistory(CutHistoryScanResult scanResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
