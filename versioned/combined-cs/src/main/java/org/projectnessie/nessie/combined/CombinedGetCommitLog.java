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
package org.projectnessie.nessie.combined;

import org.projectnessie.api.v2.TreeApi;
import org.projectnessie.api.v2.params.CommitLogParams;
import org.projectnessie.client.builder.BaseGetCommitLogBuilder;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.LogResponse;
import org.projectnessie.model.Reference;

final class CombinedGetCommitLog extends BaseGetCommitLogBuilder<CommitLogParams> {

    private final TreeApi treeApi;

    CombinedGetCommitLog(TreeApi treeApi) {
        super(CommitLogParams::forNextPage);
        this.treeApi = treeApi;
    }

    @Override
    protected CommitLogParams params() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LogResponse get(CommitLogParams p) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
