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
package org.projectnessie.nessie.cli.completer;

import static java.util.Locale.ROOT;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import org.projectnessie.nessie.cli.grammar.CompletionType;
import org.projectnessie.nessie.cli.grammar.NessieCliParser;
import org.projectnessie.nessie.cli.grammar.ParseException;
import org.projectnessie.nessie.cli.grammar.Token;
import org.projectnessie.nessie.cli.grammar.Token.TokenType;

public abstract class CliCompleter {

    private final String source;

    private final NessieCliParser parser;

    private final Consumer<NessieCliParser> producer;

    public CliCompleter(String input, int cursor, Function<String, NessieCliParser> parserForSource, Consumer<NessieCliParser> producer) {
        this.source = input.substring(0, cursor);
        this.parser = parserForSource.apply(source);
        this.producer = producer;
    }

    public NessieCliParser parser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean tryStatement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void completeWithIdentifier(String preceding, String toComplete) {
        boolean quoted = false;
        char c = !toComplete.isEmpty() ? toComplete.charAt(0) : 0;
        if (c == '\"' || c == '\'' || c == '`') {
            // in STRING_LITERAL
            quoted = true;
            toComplete = toComplete.substring(1);
            if (toComplete.endsWith("" + c)) {
                toComplete = toComplete.substring(0, toComplete.length() - 1);
            }
        }
        completeWithLiteral(parser.completionType(), preceding, toComplete, quoted);
    }

    protected abstract void completeWithLiteral(CompletionType completionType, String preceding, String toComplete, boolean quoted);

    protected abstract void tokenCandidateStartsWith(String preceding, TokenType toComplete);

    protected abstract void tokenCandidateContains(String preceding, TokenType toComplete);

    protected abstract void tokenCandidateOther(String preceding, TokenType toComplete);
}
