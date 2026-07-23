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
package org.projectnessie.versioned.storage.mongodb2;

import static com.mongodb.client.model.Filters.in;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.ID_REPO_PATH;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.TABLE_OBJS;
import static org.projectnessie.versioned.storage.mongodb2.MongoDB2Constants.TABLE_REFS;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import jakarta.annotation.Nonnull;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.projectnessie.versioned.storage.common.persist.Backend;
import org.projectnessie.versioned.storage.common.persist.PersistFactory;

public class MongoDB2Backend implements Backend {

    private final MongoDB2BackendConfig config;

    private final MongoClient client;

    private final boolean closeClient;

    private MongoCollection<Document> refs;

    private MongoCollection<Document> objs;

    public MongoDB2Backend(@Nonnull MongoDB2BackendConfig config, boolean closeClient) {
        this.config = config;
        this.client = config.client();
        this.closeClient = closeClient;
    }

    @Nonnull
    MongoCollection<Document> refs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    MongoCollection<Document> objs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private synchronized void initialize() {
        if (refs == null) {
            String databaseName = config.databaseName();
            MongoDatabase database = client.getDatabase(Objects.requireNonNull(databaseName, "Database name must be set"));
            refs = database.getCollection(TABLE_REFS);
            objs = database.getCollection(TABLE_OBJS);
        }
    }

    @Override
    @Nonnull
    public PersistFactory createFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> setupSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eraseRepositories(Set<String> repositoryIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
