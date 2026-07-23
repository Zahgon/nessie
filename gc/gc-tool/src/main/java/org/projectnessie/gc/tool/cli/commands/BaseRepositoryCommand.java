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
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import java.util.stream.Stream;
import org.apache.hadoop.conf.Configuration;
import org.projectnessie.gc.contents.LiveContentSet;
import org.projectnessie.gc.contents.LiveContentSetNotFoundException;
import org.projectnessie.gc.contents.LiveContentSetsRepository;
import org.projectnessie.gc.expire.Expire;
import org.projectnessie.gc.expire.ExpireParameters;
import org.projectnessie.gc.expire.local.DefaultLocalExpire;
import org.projectnessie.gc.files.DeleteSummary;
import org.projectnessie.gc.files.FileDeleter;
import org.projectnessie.gc.iceberg.IcebergContentToContentReference;
import org.projectnessie.gc.iceberg.IcebergContentToFiles;
import org.projectnessie.gc.iceberg.IcebergContentTypeFilter;
import org.projectnessie.gc.iceberg.files.IcebergFiles;
import org.projectnessie.gc.identify.IdentifyLiveContents;
import org.projectnessie.gc.identify.PerRefCutoffPolicySupplier;
import org.projectnessie.gc.repository.RepositoryConnector;
import org.projectnessie.gc.tool.cli.Closeables;
import org.projectnessie.gc.tool.cli.options.IcebergOptions;
import org.projectnessie.gc.tool.cli.options.LiveContentSetsStorageOptions;
import org.projectnessie.gc.tool.cli.options.MarkOptions;
import org.projectnessie.gc.tool.cli.options.SweepOptions;
import picocli.CommandLine;
import picocli.CommandLine.ExecutionException;
import picocli.CommandLine.Help.Ansi;
import picocli.CommandLine.Model.CommandSpec;

public abstract class BaseRepositoryCommand extends BaseCommand {

    @CommandLine.Mixin
    LiveContentSetsStorageOptions liveContentSetsStorageOptions;

    @CommandLine.Spec
    CommandSpec commandSpec;

    @CommandLine.Option(names = "--time-zone", description = { "Time zone ID used to show timestamps.", "Defaults to system time zone." })
    ZoneId zoneId;

    protected PrintWriter out;

    protected ZoneId zoneId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Integer call(Closeables closeables) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void preValidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Integer call(Closeables closeables, LiveContentSetsRepository liveContentSetsRepository);

    protected String instantAsString(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String asString(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void listLiveContentSets(CommandSpec commandSpec, Stream<LiveContentSet> liveContentSetStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected LiveContentSet identify(Closeables closeables, LiveContentSetsRepository liveContentSetsRepository, MarkOptions markOptions, CommandSpec commandSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int expire(LiveContentSetsRepository liveContentSetsRepository, LiveContentSet liveContentSet, SweepOptions sweepOptions, IcebergOptions icebergOptions, CommandSpec commandSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IcebergFiles createIcebergFiles(IcebergOptions icebergOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
