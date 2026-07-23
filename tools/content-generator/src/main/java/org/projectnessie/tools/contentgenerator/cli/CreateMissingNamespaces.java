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
package org.projectnessie.tools.contentgenerator.cli;

import static java.lang.String.format;
import static java.util.Collections.emptyList;
import static org.projectnessie.model.Content.Type.NAMESPACE;
import static org.projectnessie.model.Reference.ReferenceType.BRANCH;
import com.google.common.annotations.VisibleForTesting;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.immutables.value.Value;
import org.projectnessie.client.api.CommitMultipleOperationsBuilder;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Operation.Put;
import picocli.CommandLine.Command;
import picocli.CommandLine.Help.ColorScheme;
import picocli.CommandLine.Option;

/**
 * Deletes content objects.
 */
@Command(name = "create-missing-namespaces", mixinStandardHelpOptions = true, description = "Creates missing namespaces for content keys at branch HEADs.")
public class CreateMissingNamespaces extends CommittingCommand {

    @Option(names = { "-r", "--branch" }, description = "Name(s) of the branch(es) to process, defaults to all branches.")
    private List<String> branchNames = emptyList();

    @Override
    public void execute() throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value.Immutable
    interface AggregateResult {

        @Value.Parameter(order = 1)
        int branches();

        @Value.Parameter(order = 2)
        int errors();

        @Value.Parameter(order = 3)
        int createdNamespaces();

        static AggregateResult fromReferenceResult(ReferenceResult referenceResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static AggregateResult zero() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default AggregateResult add(AggregateResult other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Value.Immutable
    interface ReferenceResult {

        Branch branch();

        List<ContentKey> createdNamespaces();

        Optional<Exception> error();
    }

    private ReferenceResult processReference(NessieApiV2 api, Branch branch) {
        if (isVerbose()) {
            spec.commandLine().getOut().printf("  processing branch %s...%n", branch.getName());
        }
        ImmutableReferenceResult.Builder result = ImmutableReferenceResult.builder().branch(branch);
        try {
            List<ContentKey> missingNamespaces = collectMissingNamespaceKeys(api, branch);
            if (!missingNamespaces.isEmpty()) {
                if (isVerbose()) {
                    spec.commandLine().getOut().printf("    creating %d namespaces...%n", missingNamespaces.size());
                    missingNamespaces.forEach(k -> spec.commandLine().getOut().printf("      - %s%n", k));
                }
                commitCreateNamespaces(api, branch, missingNamespaces);
                result.createdNamespaces(missingNamespaces);
                if (isVerbose()) {
                    spec.commandLine().getOut().println("    ... committed.");
                }
            } else {
                if (isVerbose()) {
                    spec.commandLine().getOut().println("    all namespaces present.");
                }
            }
        } catch (Exception e) {
            result.error(e);
        }
        return result.build();
    }

    @VisibleForTesting
    static Stream<Branch> branchesStream(NessieApiV2 api, Predicate<String> includeBranch) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    void commitCreateNamespaces(NessieApiV2 api, Branch branch, List<ContentKey> missingNamespaces) throws NessieNotFoundException, NessieConflictException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    static List<ContentKey> collectMissingNamespaceKeys(NessieApiV2 api, Branch branch) throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
