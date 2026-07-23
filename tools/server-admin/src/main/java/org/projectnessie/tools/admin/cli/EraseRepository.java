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
package org.projectnessie.tools.admin.cli;

import static org.projectnessie.versioned.storage.common.logic.Logics.repositoryLogic;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.logic.RepositoryDescription;
import org.projectnessie.versioned.storage.common.logic.RepositoryLogic;
import org.projectnessie.versioned.storage.common.persist.Persist;
import picocli.CommandLine;

@CommandLine.Command(name = "erase-repository", mixinStandardHelpOptions = true, description = "Erase current Nessie repository (all data will be lost) and optionally re-initialize it.")
public class EraseRepository extends BaseCommand {

    @CommandLine.Option(names = { "-r", "--re-initialize" }, description = "Re-initialize the repository after erasure. If set, provides the default branch name for the new repository.")
    private String newDefaultBranch;

    @CommandLine.Option(names = { "--confirmation-code" }, description = "Confirmation code for erasing the repository (will be emitted by this command if not set).")
    private String confirmationCode;

    @Override
    public Integer call() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getConfirmationCode(Persist persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
