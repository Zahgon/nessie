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
package org.projectnessie.catalog.files.s3;

import static java.lang.String.format;
import static org.projectnessie.catalog.files.s3.S3Utils.iamEscapeString;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import com.github.benmanes.caffeine.cache.Scheduler;
import java.io.IOException;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import org.projectnessie.catalog.files.api.StorageLocations;
import org.projectnessie.catalog.files.config.S3ClientIam;
import org.projectnessie.storage.uri.StorageUri;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.MappingIterator;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

final class S3IamPolicies {

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    private S3IamPolicies() {
    }

    static String locationDependentPolicy(S3ClientIam clientIam, StorageLocations locations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ParsedIamStatements {

        static final LoadingCache<String, ObjectNode> STATEMENTS = Caffeine.newBuilder().maximumSize(2000).expireAfterAccess(Duration.of(1, ChronoUnit.HOURS)).scheduler(Scheduler.systemScheduler()).build(ParsedIamStatements::parseStatement);

        private static ObjectNode parseStatement(String stmt) {
            requireJsonObjectShape(stmt);
            try (MappingIterator<JsonNode> values = MAPPER.readerFor(JsonNode.class).readValues(stmt)) {
                if (!values.hasNext()) {
                    throw new IOException("Invalid statement");
                }
                JsonNode value = values.nextValue();
                if (!(value instanceof ObjectNode node)) {
                    throw new IOException("Invalid statement");
                }
                if (values.hasNext()) {
                    throw new IOException("Invalid statement");
                }
                return node;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        private static void requireJsonObjectShape(String stmt) {
            String trimmed = stmt.trim();
            if (!trimmed.startsWith("{") || !trimmed.endsWith("}")) {
                throw new RuntimeException(new IOException("Invalid statement"));
            }
        }
    }
}
