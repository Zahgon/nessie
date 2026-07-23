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

import static java.lang.String.format;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;
import static org.projectnessie.client.NessieConfigConstants.CONF_NESSIE_CLIENT_NAME;
import static org.projectnessie.nessie.cli.commands.CommandsFactory.buildCommandInstance;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.Callable;
import org.apache.iceberg.exceptions.ServiceFailureException;
import org.apache.iceberg.rest.RESTCatalog;
import org.jline.reader.EndOfFileException;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.MaskingCallback;
import org.jline.reader.UserInterruptException;
import org.jline.reader.impl.DefaultParser;
import org.jline.terminal.Size;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.terminal.impl.DumbTerminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.projectnessie.api.NessieVersion;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.client.http.HttpClientException;
import org.projectnessie.client.rest.NessieServiceException;
import org.projectnessie.error.BaseNessieClientServerException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Detached;
import org.projectnessie.model.Reference;
import org.projectnessie.model.Tag;
import org.projectnessie.nessie.cli.cmdspec.CommandSpec;
import org.projectnessie.nessie.cli.cmdspec.ImmutableConnectCommandSpec;
import org.projectnessie.nessie.cli.commands.NessieCommand;
import org.projectnessie.nessie.cli.grammar.NessieCliParser;
import org.projectnessie.nessie.cli.grammar.Node;
import org.projectnessie.nessie.cli.grammar.ParseException;
import org.projectnessie.nessie.cli.grammar.Token;
import org.projectnessie.nessie.cli.grammar.ast.Script;
import org.projectnessie.nessie.cli.grammar.ast.SingleStatement;
import picocli.CommandLine;
import picocli.CommandLine.ArgGroup;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

@Command(name = "nessie-cli.jar", description = { "", "The Nessie CLI", "See https://projectnessie.org/nessie-latest/cli/ for documentation.", "" }, mixinStandardHelpOptions = true, versionProvider = NessieVersionProvider.class)
public class NessieCliImpl extends BaseNessieCli implements Callable<Integer> {

    public static final String OPTION_COMMAND = "--command";

    public static final String OPTION_SCRIPT = "--run-script";

    public static final String OPTION_QUIET = "--quiet";

    public static final String OPTION_NO_UP_TO_DATE_CHECK = "--no-up-to-date-check";

    public static final String OPTION_HISTORY = "--history";

    public static final String OPTION_HISTORY_FILE = "--history-file";

    public static final String OPTION_KEEP_RUNNING = "--keep-running";

    public static final String OPTION_CONTINUE_ON_ERROR = "--continue-on-error";

    public static final String OPTION_NON_ANSI = "--non-ansi";

    public static final String OPTION_PLAIN = "--plain";

    public static final String OPTION_STDOUT = "--stdout";

    public static final String HISTORY_FILE_DEFAULT = "~/.nessie/nessie-cli.history";

    public static final AttributedStyle STYLE_ERROR_HIGHLIGHT = STYLE_ERROR.italic().bold();

    public static final AttributedStyle STYLE_ERROR_DELIGHT = STYLE_ERROR.italic().faint();

    public static final AttributedStyle STYLE_ERROR_EMPHASIZE1 = STYLE_ERROR.italic().underline();

    public static final AttributedStyle STYLE_ERROR_EMPHASIZE2 = STYLE_ERROR.bold().italic().underline();

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    private String prompt;

    private String rightPrompt;

    @ArgGroup(exclusive = false, heading = """
        
        Statements to execute before or without running the REPL
        ========================================================
        
        """)
    private CommandsToRun commandsToRun;

    @Option(names = { "-P", OPTION_PLAIN, OPTION_NON_ANSI }, description = { "Use plain output mode: disable ANSI mode and bypass jline cursor control.", "Required for shell redirection (>) and pipes (|) in non-interactive runs (-c, -s).", OPTION_NON_ANSI + " is kept as an alias for backwards compatibility." }, defaultValue = "false")
    private boolean dumbTerminal;

    @Option(names = { "-S", OPTION_STDOUT }, description = { "Use standard in/out streams for communicating with the operator instead of opening", "the controlling PTY. This makes shell redirection (>) and pipes (|) work even", "in environments where jline can still detect a TTY (e.g. interactive shells).", "Implies " + OPTION_PLAIN + " (no ANSI control sequences are emitted)." }, defaultValue = "false")
    private boolean stdoutTerminal;

    @Option(names = { "-q", OPTION_QUIET }, description = { "Quiet option - omit the welcome and exit output." })
    private boolean quiet;

    @Option(names = { OPTION_NO_UP_TO_DATE_CHECK }, description = { "Optionally disable the up-to-date check.", "Only effective if " + OPTION_QUIET + " is not specified." })
    private boolean noUpToDateCheck;

    @SuppressWarnings("FieldCanBeLocal")
    @Option(names = { "-H", OPTION_HISTORY }, description = { "Allows disabling the command history file in the REPL.", "Default is to save the command history." }, defaultValue = "true", negatable = true)
    private boolean history = true;

    @Option(names = { "-j", OPTION_HISTORY_FILE }, description = { "Specify an alternative history file for the REPL." }, defaultValue = HISTORY_FILE_DEFAULT, showDefaultValue = CommandLine.Help.Visibility.ALWAYS)
    private Path historyFile = Paths.get(HISTORY_FILE_DEFAULT);

    @ArgGroup(exclusive = false, heading = """
        
        Connect options
        ===============
        
        """)
    private ConnectOptions connectOptions;

    public NessieCliImpl() {
        updatePrompt();
    }

    @Override
    public void setCurrentReference(Reference currentReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void connected(NessieApiV2 nessieApi, RESTCatalog icebergClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkVersion() {
        if (noUpToDateCheck) {
            return;
        }
        Terminal terminal = terminal();
        @SuppressWarnings("resource")
        PrintWriter writer = writer();
        String version = NessieVersion.NESSIE_VERSION;
        if (version.endsWith("-SNAPSHOT")) {
            writer.println();
            writer.println(new AttributedString("You are running a SNAPSHOT version of Nessie CLI.", STYLE_YELLOW).toAnsi(terminal));
        } else {
            try {
                String latestNessieReleaseUrl = "https://api.github.com/repos/projectnessie/nessie/releases/latest";
                URL url = new URL(latestNessieReleaseUrl);
                URLConnection conn = requireNonNull(url, latestNessieReleaseUrl).openConnection();
                ObjectNode latestRelease;
                try (var input = conn.getInputStream()) {
                    latestRelease = MAPPER.readValue(input, ObjectNode.class);
                }
                String latestReleaseVersion = latestRelease.get("tag_name").stringValue().replace("nessie-", "");
                if (!version.equals(latestReleaseVersion)) {
                    writer.println(new AttributedString("You are running version " + version + ", which is not the latest release version " + latestReleaseVersion + ".", STYLE_YELLOW).toAnsi(terminal));
                    writer.println("Please download the latest version of the Nessie CLI from " + latestRelease.get("html_url").stringValue());
                } else {
                    writer.println("You are running the latest release of Nessie CLI");
                }
            } catch (IOException | JacksonException e) {
                writer.println("Cannot check for the latest Nessie release version: " + new AttributedString(e.toString(), STYLE_ERROR).toAnsi(terminal));
            }
        }
        writer.println();
    }

    boolean connectTo(ConnectOptions connectOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void runCommands(CommandsToRun commandsToRun) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean runScript(CommandsToRun commandsToRun) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean parseAndExecuteScript(String scriptSource, boolean continueOnError, boolean echoStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean parseAndExecuteSingleStatement(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean executeCommand(String source, CommandSpec commandSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void handleException(Exception e, CommandSpec commandSpec, String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void handleParseException(String input, ParseException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void runRepl() {
        LineReaderBuilder readerBuilder = LineReaderBuilder.builder().terminal(terminal()).//
        parser(new DefaultParser().blockCommentDelims(new DefaultParser.BlockCommentDelims("/*", "*/")).lineCommentDelims(new String[] { "--" })).//
        completer(new NessieCliCompleter(this)).//
        highlighter(new NessieCliHighlighter()).//
        variable(LineReader.INDENTATION, 2).variable(LineReader.LIST_MAX, 100).//
        // Nessie CLI syntax is case-insensitive
        option(LineReader.Option.CASE_INSENSITIVE_SEARCH, true).option(LineReader.Option.CASE_INSENSITIVE, true).//
        option(LineReader.Option.USE_FORWARD_SLASH, // use forward slash in directory separator
        true).option(LineReader.Option.DISABLE_EVENT_EXPANSION, true);
        if (history) {
            if (historyFile.getNameCount() > 0) {
                Path f = historyFile;
                String first = f.getName(0).toString();
                if ("$HOME".equals(first) || "%HOME%".equals(first) || "~".equals(first)) {
                    Path userDir = Paths.get(System.getProperty("user.home"));
                    f = userDir.resolve(f.subpath(1, f.getNameCount()));
                }
                try {
                    Files.createDirectories(f.getParent());
                } catch (IOException e) {
                    // ignore for now
                }
                readerBuilder.variable(LineReader.HISTORY_FILE, f);
            }
        } else {
            readerBuilder.variable(LineReader.DISABLE_HISTORY, true);
        }
        LineReader reader = readerBuilder.build();
        while (getExitWithCode() == null) {
            String line;
            try {
                line = reader.readLine(prompt, rightPrompt, (MaskingCallback) null, null);
            } catch (UserInterruptException e) {
                // ignore
                continue;
            } catch (EndOfFileException e) {
                break;
            }
            if (line.trim().isBlank()) {
                continue;
            }
            parseAndExecuteScript(line, false, false);
        }
        if (!quiet) {
            @SuppressWarnings("resource")
            PrintWriter writer = writer();
            writer.println("\nBye\n");
        }
    }

    private void updatePrompt() {
        AttributedStringBuilder prompt = new AttributedStringBuilder();
        AttributedStringBuilder rightPrompt = new AttributedStringBuilder();
        if (nessieApi().isEmpty()) {
            prompt.append("Not connected - use 'CONNECT TO' statement\n", STYLE_YELLOW.bold());
            prompt.append("Nessie", STYLE_YELLOW.bold());
        } else {
            Reference currentReference = getCurrentReference();
            if (currentReference instanceof Branch) {
                prompt.append(currentReference.getName(), STYLE_GREEN.bold());
            } else if (currentReference instanceof Tag) {
                prompt.append(currentReference.getName(), STYLE_BLUE.bold());
            } else if (currentReference instanceof Detached) {
                if (currentReference.getHash() != null) {
                    prompt.append('@');
                    prompt.append(currentReference.getHash(), STYLE_FAINT.italic());
                }
            }
        }
        prompt.append("> ");
        this.prompt = prompt.toAnsi();
        this.rightPrompt = rightPrompt.toAnsi(terminal());
    }
}
