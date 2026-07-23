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
package org.projectnessie.nessie.cli.jsonpretty;

import static org.jline.utils.AttributedStyle.CYAN;
import static org.jline.utils.AttributedStyle.GREEN;
import static org.jline.utils.AttributedStyle.YELLOW;
import java.io.PrintWriter;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;
import org.projectnessie.nessie.cli.jsongrammar.JsonCLexer;
import org.projectnessie.nessie.cli.jsongrammar.Token;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * Minimalistic JSON pretty-print and highlighting.
 */
public class JsonPretty {

    private final Terminal terminal;

    private final PrintWriter writer;

    private static final AttributedStyle STYLE_BOOL = AttributedStyle.DEFAULT.bold().foreground(YELLOW);

    private static final AttributedStyle STYLE_NULL = AttributedStyle.DEFAULT.bold().foreground(YELLOW);

    private static final AttributedStyle STYLE_STRING = AttributedStyle.DEFAULT.bold().foreground(GREEN);

    private static final AttributedStyle STYLE_NUMBER = AttributedStyle.DEFAULT.foreground(CYAN);

    private static final AttributedStyle STYLE_SEPARATOR = AttributedStyle.DEFAULT;

    private static final AttributedStyle STYLE_BRACKET_BRACE = AttributedStyle.DEFAULT;

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    public JsonPretty(Terminal terminal, PrintWriter writer) {
        this.terminal = terminal;
        this.writer = writer;
    }

    public void prettyPrintObject(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prettyPrint(String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void newLine(int indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(Token token, AttributedStyle style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
