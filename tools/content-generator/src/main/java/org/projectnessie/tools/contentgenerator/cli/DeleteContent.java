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

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.model.Branch;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.Operation;
import picocli.CommandLine.Command;

/**
 * Deletes content objects.
 */
@Command(name = "delete", mixinStandardHelpOptions = true, description = "Delete selected content objects")
public class DeleteContent extends BulkCommittingCommand {

    @Override
    protected void processBatch(NessieApiV2 api, Branch ref, List<ContentKey> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Iterator<List<ContentKey>> partitionKeys(Stream<ContentKey> input, int batchSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
