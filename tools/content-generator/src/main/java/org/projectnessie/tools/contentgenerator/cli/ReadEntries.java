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

import java.io.PrintWriter;
import java.util.List;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.error.NessieNotFoundException;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "entries", mixinStandardHelpOptions = true, description = "List entries (keys) with the associated object type, ID and (optionally) content.")
public class ReadEntries extends AbstractCommand {

    @Option(names = { "-r", "--ref" }, description = "Name of the branch/tag to read content from, defaults to 'main'")
    private String ref = "main";

    @Option(names = { "-H", "--hash" }, description = "Hash of the commit to read content from, defaults to HEAD. Relative lookups are accepted.")
    private String hash;

    @Option(names = { "-C", "--with-content" }, description = "Include content for each entry.")
    private boolean withContent;

    @Option(names = { "-L", "--limit" }, description = "Limit the number of entries to read. A value <= 0 means unlimited. Defaults to 0.")
    private long limit = 0;

    @Override
    public void execute() throws NessieNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
