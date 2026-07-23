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
package org.projectnessie.nessie.cli.cli;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;
import static org.jline.utils.AttributedStyle.BLUE;
import static org.jline.utils.AttributedStyle.CYAN;
import static org.jline.utils.AttributedStyle.GREEN;
import static org.jline.utils.AttributedStyle.RED;
import static org.jline.utils.AttributedStyle.YELLOW;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Optional;
import org.apache.iceberg.rest.RESTCatalog;
import org.apache.iceberg.rest.RESTSessionCatalog;
import org.apache.iceberg.rest.ResourcePaths;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.model.Reference;
import org.projectnessie.nessie.cli.grammar.NessieCliLexer;
import org.projectnessie.nessie.cli.grammar.NessieCliParser;
import org.projectnessie.nessie.cli.grammar.Token;

public abstract class BaseNessieCli {

    public static final AttributedStyle STYLE_ERROR = AttributedStyle.DEFAULT.foreground(RED);

    public static final AttributedStyle STYLE_FAIL = AttributedStyle.DEFAULT.bold().foreground(RED);

    public static final AttributedStyle STYLE_FAINT = AttributedStyle.DEFAULT.faint();

    public static final AttributedStyle STYLE_YELLOW = AttributedStyle.DEFAULT.foreground(YELLOW);

    public static final AttributedStyle STYLE_GREEN = AttributedStyle.DEFAULT.foreground(GREEN);

    public static final AttributedStyle STYLE_BLUE = AttributedStyle.DEFAULT.foreground(BLUE);

    public static final AttributedStyle STYLE_SUCCESS = AttributedStyle.DEFAULT.foreground(GREEN);

    public static final AttributedStyle STYLE_BOLD = AttributedStyle.DEFAULT.italic().bold();

    public static final AttributedStyle STYLE_KEY = AttributedStyle.BOLD;

    public static final AttributedStyle STYLE_COMMAND_NAME = AttributedStyle.BOLD;

    public static final AttributedStyle STYLE_INFO = AttributedStyle.DEFAULT.foreground(CYAN);

    public static final AttributedStyle STYLE_ITALIC_BOLD = AttributedStyle.DEFAULT.italic().bold();

    public static final AttributedStyle STYLE_UNDERLINE_BOLD = AttributedStyle.DEFAULT.underline().bold();

    public static final AttributedStyle STYLE_HEADING = STYLE_UNDERLINE_BOLD;

    private Integer exitWithCode;

    private NessieApiV2 nessieApi;

    private RESTCatalog icebergClient;

    private Reference currentReference;

    private Terminal terminal;

    public Integer getExitWithCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExitWithCode(int exitCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTerminal(Terminal terminal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrintWriter writer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exitRepl(int exitCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Terminal terminal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean dumbTerminal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentReference(Reference currentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Reference getCurrentReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void connected(NessieApiV2 nessieApi, RESTCatalog icebergClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<NessieApiV2> nessieApi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NessieApiV2 mandatoryNessieApi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<RESTCatalog> icebergClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RESTCatalog mandatoryIcebergClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NessieCliParser newParserForSource(String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void verifyAnyConnected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
