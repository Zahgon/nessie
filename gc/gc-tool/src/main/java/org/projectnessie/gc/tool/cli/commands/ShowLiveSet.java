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
package org.projectnessie.gc.tool.cli.commands;

import static java.lang.String.format;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import org.projectnessie.gc.contents.ContentReference;
import org.projectnessie.gc.contents.LiveContentSet;
import org.projectnessie.gc.contents.LiveContentSetsRepository;
import org.projectnessie.gc.files.FileReference;
import org.projectnessie.gc.tool.cli.options.EnvironmentDefaultProvider;
import org.projectnessie.storage.uri.StorageUri;
import picocli.CommandLine;
import picocli.CommandLine.Help.Ansi;

@CommandLine.Command(name = "show", mixinStandardHelpOptions = true, defaultValueProvider = EnvironmentDefaultProvider.class, description = "Show information of a live-content-set, " + "must not be used with the in-memory contents-storage.")
public class ShowLiveSet extends BaseLiveSetCommand {

    @CommandLine.Option(names = { "-D", "--with-deferred-deletes" }, description = "Show deferred deletes.")
    private boolean showDeferredDeletes;

    @CommandLine.Option(names = { "-C", "--with-content-references" }, description = "Show content references.")
    private boolean showContentReferences;

    @CommandLine.Option(names = { "-B", "--with-base-locations" }, description = "Show base locations.")
    private boolean showBaseLocations;

    @Override
    protected Integer call(LiveContentSet liveContentSet, LiveContentSetsRepository liveContentSetsRepository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
