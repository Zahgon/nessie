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
package org.projectnessie.client.builder;

import java.util.HashMap;
import java.util.Map;
import org.projectnessie.client.api.OnBranchBuilder;
import org.projectnessie.model.CommitMeta;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.MergeBehavior;
import org.projectnessie.model.MergeKeyBehavior;

public abstract class BaseMergeTransplantBuilder<B extends OnBranchBuilder<B>> extends BaseOnBranchBuilder<B> {

    protected String fromRefName;

    protected Boolean keepIndividualCommits;

    protected Boolean dryRun;

    protected Boolean returnConflictAsResult;

    protected Boolean fetchAdditionalInfo;

    protected MergeBehavior defaultMergeMode;

    protected Map<ContentKey, MergeKeyBehavior> mergeModes;

    protected String message;

    protected CommitMeta commitMeta;

    @SuppressWarnings("unchecked")
    public B message(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B commitMeta(CommitMeta commitMeta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B fromRefName(String fromRefName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B keepIndividualCommits(boolean keepIndividualCommits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B dryRun(boolean dryRun) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B fetchAdditionalInfo(boolean fetchAdditionalInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B returnConflictAsResult(boolean returnConflictAsResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B defaultMergeMode(MergeBehavior mergeBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B mergeMode(ContentKey key, MergeBehavior mergeBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B mergeKeyBehavior(MergeKeyBehavior mergeKeyBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
