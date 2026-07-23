/*
 * Copyright (C) 2020 Dremio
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

import static java.util.stream.Collectors.toList;
import static org.projectnessie.model.ContentKey.fromPathString;
import static org.projectnessie.tools.contentgenerator.keygen.KeyGenerator.newKeyGenerator;
import jakarta.validation.constraints.Min;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.projectnessie.client.api.CommitMultipleOperationsBuilder;
import org.projectnessie.client.api.NessieApiV2;
import org.projectnessie.error.BaseNessieClientServerException;
import org.projectnessie.error.NessieConflictException;
import org.projectnessie.error.NessieReferenceNotFoundException;
import org.projectnessie.model.Branch;
import org.projectnessie.model.Content;
import org.projectnessie.model.ContentKey;
import org.projectnessie.model.GetMultipleContentsResponse;
import org.projectnessie.model.ImmutableDeltaLakeTable;
import org.projectnessie.model.ImmutableIcebergTable;
import org.projectnessie.model.ImmutableIcebergView;
import org.projectnessie.model.ImmutableUDF;
import org.projectnessie.model.Namespace;
import org.projectnessie.model.Operation.Put;
import org.projectnessie.model.Tag;
import org.projectnessie.model.UDF;
import org.projectnessie.model.types.ContentTypes;
import org.projectnessie.tools.contentgenerator.keygen.KeyGenerator;
import picocli.CommandLine.Command;
import picocli.CommandLine.ITypeConverter;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;

@Command(name = "generate", mixinStandardHelpOptions = true, description = "Generate commits")
public class GenerateContent extends CommittingCommand {

    @Option(names = { "-b", "--num-branches" }, defaultValue = "1", description = "Number of branches to use.")
    private int branchCount;

    @Option(names = { "-T", "--tag-probability" }, defaultValue = "0", description = "Probability to create a new tag off the last commit.")
    private double newTagProbability;

    @Option(names = { "-D", "--default-branch" }, description = "Name of the default branch, uses the server's default branch if not specified.")
    private String defaultBranchName;

    @Min(value = 1, message = "Must create at least one commit.")
    @Option(names = { "-n", "--num-commits" }, required = true, defaultValue = "100", description = "Number of commits to create.")
    private int numCommits;

    @Option(names = { "-d", "--duration" }, description = "Runtime duration, equally distributed among the number of commits to create. " + "See java.time.Duration for argument format details.")
    private Duration runtimeDuration;

    @Min(value = 1, message = "Must use at least one table (content-key).")
    @Option(names = { "-t", "--num-tables" }, defaultValue = "1", description = "Number of table names, each commit chooses a random table (content-key).")
    private int numTables;

    @Option(names = "--type", defaultValue = "ICEBERG_TABLE", description = "Content-types to generate. Defaults to ICEBERG_TABLE. Possible values: " + "ICEBERG_TABLE, ICEBERG_VIEW, DELTA_LAKE_TABLE", converter = ContentTypeConverter.class)
    private Content.Type contentType;

    @Option(names = "--key-pattern")
    private String keyPattern;

    @Option(names = "--puts-per-commit", defaultValue = "1")
    private int putsPerCommit;

    @Option(names = "--continue-on-error", defaultValue = "false")
    private boolean continueOnError;

    @Override
    public void execute() throws BaseNessieClientServerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ContentKey> generateTableNames(String runStartTime) {
        IntFunction<ContentKey> mapper;
        if (keyPattern != null) {
            KeyGenerator generator = newKeyGenerator(keyPattern);
            mapper = i -> fromPathString(generator.generate());
        } else {
            mapper = i -> ContentKey.of(String.format("create-contents-%s", runStartTime), "contents", Integer.toString(i));
        }
        return IntStream.range(0, numTables).mapToObj(mapper).collect(toList());
    }

    private Content createContents(Content currentContents, ThreadLocalRandom random, String contentId) {
        if (contentType.equals(Content.Type.ICEBERG_TABLE)) {
            ImmutableIcebergTable.Builder icebergBuilder = ImmutableIcebergTable.builder().snapshotId(random.nextLong()).schemaId(random.nextInt()).specId(random.nextInt()).sortOrderId(random.nextInt()).metadataLocation("metadata " + random.nextLong());
            if (currentContents != null) {
                icebergBuilder.id(currentContents.getId());
            }
            if (contentId != null) {
                icebergBuilder.id(contentId);
            }
            return icebergBuilder.build();
        }
        if (contentType.equals(Content.Type.DELTA_LAKE_TABLE)) {
            ImmutableDeltaLakeTable.Builder deltaBuilder = ImmutableDeltaLakeTable.builder().lastCheckpoint("Last checkpoint foo bar " + random.nextLong()).addMetadataLocationHistory("metadata location history " + random.nextLong());
            for (int i = 0; i < random.nextInt(4); i++) {
                deltaBuilder.lastCheckpoint("Another checkpoint " + random.nextLong()).addMetadataLocationHistory("Another metadata location " + random.nextLong());
            }
            if (currentContents != null) {
                deltaBuilder.id(currentContents.getId());
            }
            if (contentId != null) {
                deltaBuilder.id(contentId);
            }
            return deltaBuilder.build();
        }
        if (contentType.equals(Content.Type.ICEBERG_VIEW)) {
            @SuppressWarnings("deprecation")
            ImmutableIcebergView.Builder viewBuilder = ImmutableIcebergView.builder().metadataLocation("metadata " + random.nextLong()).versionId(random.nextInt()).schemaId(random.nextInt()).dialect("Spark-" + random.nextInt()).sqlText("SELECT blah FROM meh;");
            if (currentContents != null) {
                viewBuilder.id(currentContents.getId());
            }
            if (contentId != null) {
                viewBuilder.id(contentId);
            }
            return viewBuilder.build();
        }
        if (contentType.equals(Content.Type.UDF)) {
            ImmutableUDF.Builder udfBuilder = UDF.builder().metadataLocation("metadata " + random.nextLong());
            if (currentContents != null) {
                udfBuilder.id(currentContents.getId());
            }
            if (contentId != null) {
                udfBuilder.id(contentId);
            }
            return udfBuilder.build();
        }
        throw new UnsupportedOperationException(String.format("Content type %s not supported", contentType.name()));
    }

    public static final class ContentTypeConverter implements ITypeConverter<Content.Type> {

        @Override
        public Content.Type convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
