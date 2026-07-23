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
package org.projectnessie.gc.tool.cli.options;

import com.google.common.collect.Maps;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.projectnessie.gc.identify.CutoffPolicy;
import org.projectnessie.gc.identify.PerRefCutoffPolicySupplier;
import picocli.CommandLine;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.ParameterException;

public class MarkOptions {

    @SuppressWarnings({ "JavaTimeDefaultTimeZone", "TimeInStaticInitializer" })
    public static final ZonedDateTime NOW = ZonedDateTime.now();

    @CommandLine.Mixin
    NessieOptions nessie;

    @CommandLine.Option(names = { "-R", "--cutoff-ref-time" }, description = "Reference timestamp for durations specified for --cutoff. Defaults to 'now'.")
    ZonedDateTime cutoffPolicyRefTime = NOW;

    @CommandLine.Option(names = { "-c", "--default-cutoff" }, description = { "Default cutoff policy. Policies can be one of:", "- number of commits as an integer value", "- a duration (see java.time.Duration)", "- an ISO instant", "- 'NONE', means everything's considered as live" }, defaultValue = "NONE")
    String defaultCutoffPolicy;

    @CommandLine.Option(names = { "-C", "--cutoff" }, arity = "*", split = ",", description = { "Cutoff policies per reference names. Supplied as a ref-name-pattern=policy tuple.", "Reference name patterns are regular expressions.", "Policies can be one of:", "- number of commits as an integer value", "- a duration (see java.time.Duration)", "- an ISO instant", "- 'NONE', means everything's considered as live" })
    Map<String, String> cutoffPolicies = new LinkedHashMap<>();

    @CommandLine.Option(names = "--write-live-set-id-to", description = "Optional, the file name to persist the created live-set-id to.")
    Path liveSetIdFile;

    @CommandLine.Option(names = "--identify-parallelism", defaultValue = "4", description = "Number of Nessie references that can be walked in parallel.")
    int parallelism;

    @CommandLine.Spec
    CommandSpec commandSpec;

    public NessieOptions getNessie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getParallelism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getLiveSetIdFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PerRefCutoffPolicySupplier createPerRefCutoffPolicySupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CutoffPolicy defaultCutoffPolicy() {
        return parseCutoffPolicy(defaultCutoffPolicy, () -> "default cutoff policy");
    }

    CutoffPolicy parseCutoffPolicy(String value, Supplier<String> errorMessageSuffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
