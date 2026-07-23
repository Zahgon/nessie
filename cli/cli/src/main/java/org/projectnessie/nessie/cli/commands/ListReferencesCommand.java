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
package org.projectnessie.nessie.cli.commands;

import static java.lang.String.format;
import static org.projectnessie.nessie.cli.cli.BaseNessieCli.STYLE_FAINT;
import java.util.List;
import java.util.stream.Stream;
import org.jline.utils.AttributedStringBuilder;
import org.projectnessie.client.api.GetAllReferencesBuilder;
import org.projectnessie.model.FetchOption;
import org.projectnessie.nessie.cli.cli.BaseNessieCli;
import org.projectnessie.nessie.cli.cmdspec.ListReferencesCommandSpec;
import org.projectnessie.nessie.cli.grammar.Node;
import org.projectnessie.nessie.cli.grammar.Token;

public class ListReferencesCommand extends NessieListingCommand<ListReferencesCommandSpec> {

    public ListReferencesCommand() {
    }

    @Override
    protected Stream<String> executeListing(BaseNessieCli cli, ListReferencesCommandSpec spec) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String description() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<List<Node.NodeType>> matchesNodeTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
