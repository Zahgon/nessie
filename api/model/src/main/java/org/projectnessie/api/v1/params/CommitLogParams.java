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
package org.projectnessie.api.v1.params;

import java.util.Objects;
import java.util.StringJoiner;
import javax.annotation.Nullable;
import javax.validation.constraints.Pattern;
import javax.ws.rs.QueryParam;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.projectnessie.model.FetchOption;
import org.projectnessie.model.Validation;

/**
 * The purpose of this class is to include optional parameters that can be passed to {@code
 * HttpTreeApi#getCommitLog(String, CommitLogParams)}.
 *
 * <p>For easier usage of this class, there is {@link CommitLogParams#builder()}, which allows
 * configuring/setting the different parameters.
 */
public class CommitLogParams extends AbstractParams<CommitLogParams> {

    @Nullable
    @jakarta.annotation.Nullable
    @Pattern(regexp = Validation.HASH_REGEX, message = Validation.HASH_MESSAGE)
    @jakarta.validation.constraints.Pattern(regexp = Validation.HASH_REGEX, message = Validation.HASH_MESSAGE)
    @Parameter(description = "Hash on the given ref to start from (in chronological sense), the 'far' end of the commit log, returned 'late' in the result.", examples = { @ExampleObject(ref = "nullHash"), @ExampleObject(ref = "hash") })
    @QueryParam("startHash")
    @jakarta.ws.rs.QueryParam("startHash")
    private String startHash;

    @Nullable
    @jakarta.annotation.Nullable
    @Pattern(regexp = Validation.HASH_OR_RELATIVE_COMMIT_SPEC_REGEX, message = Validation.HASH_OR_RELATIVE_COMMIT_SPEC_MESSAGE)
    @jakarta.validation.constraints.Pattern(regexp = Validation.HASH_OR_RELATIVE_COMMIT_SPEC_REGEX, message = Validation.HASH_OR_RELATIVE_COMMIT_SPEC_MESSAGE)
    @Parameter(description = "Hash on the given ref to end at (in chronological sense), the 'near' end of the commit log, returned 'early' in the result.", examples = { @ExampleObject(ref = "nullHash"), @ExampleObject(ref = "hash") })
    @QueryParam("endHash")
    @jakarta.ws.rs.QueryParam("endHash")
    private String endHash;

    @Nullable
    @jakarta.annotation.Nullable
    @Parameter(description = """
        A Common Expression Language (CEL) expression. An intro to CEL can be found at https://github.com/google/cel-spec/blob/master/doc/intro.md.
        
        Usable variables within the expression are:
        
        - 'commit' with fields 'author' (string), 'committer' (string), 'commitTime' (timestamp), 'hash' (string), ',message' (string), 'properties' (map)
        
        - 'operations' (list), each operation has the fields 'type' (string, either 'PUT' or 'DELETE'), 'key' (string, namespace + table name), 'keyElements' (list of strings), 'namespace' (string), 'namespaceElements' (list of strings) and 'name' (string, the "simple" table name)
        
        Note that the expression can only test against 'operations', if 'fetch' is set to 'ALL'.
        
        Hint: when filtering commits, you can determine whether commits are "missing" (filtered) by checking whether 'LogEntry.parentCommitHash' is different from the hash of the previous commit in the log response.""", examples = { @ExampleObject(ref = "expr_by_commit_author"), @ExampleObject(ref = "expr_by_commit_committer"), @ExampleObject(ref = "expr_by_commitTime"), @ExampleObject(ref = "expr_by_commit_operations_table_name"), @ExampleObject(ref = "expr_by_commit_operations_type") })
    @QueryParam("filter")
    @jakarta.ws.rs.QueryParam("filter")
    private String filter;

    @Parameter(description = "Specify how much information to be returned. Will fetch additional metadata such as parent commit hash and operations in a commit, for each commit if set to 'ALL'.")
    @QueryParam("fetch")
    @jakarta.ws.rs.QueryParam("fetch")
    @Nullable
    @jakarta.annotation.Nullable
    private FetchOption fetchOption;

    public CommitLogParams() {
    }

    @org.immutables.builder.Builder.Constructor
    CommitLogParams(@Nullable @jakarta.annotation.Nullable String startHash, @Nullable @jakarta.annotation.Nullable String endHash, @Nullable @jakarta.annotation.Nullable Integer maxRecords, @Nullable @jakarta.annotation.Nullable String pageToken, @Nullable @jakarta.annotation.Nullable String filter, @Nullable @jakarta.annotation.Nullable FetchOption fetchOption) {
        super(maxRecords, pageToken);
        this.startHash = startHash;
        this.endHash = endHash;
        this.filter = filter;
        this.fetchOption = fetchOption;
    }

    @Nullable
    @jakarta.annotation.Nullable
    public String startHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    public String endHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    public String filter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @jakarta.annotation.Nullable
    public FetchOption fetchOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CommitLogParamsBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CommitLogParams empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommitLogParams forNextPage(String pageToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
