/*
 * Copyright (C) 2026 Dremio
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
package org.projectnessie.events.ri.messaging.nats.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.quarkiverse.reactive.messaging.nats.jetstream.client.mapper.Serializer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import java.io.IOException;
import org.projectnessie.model.ser.Views;

// This type does effectively the same thing as the old ViewAwareJsonPayloadMapper.
@ApplicationScoped
// Want to replace
@Alternative
public class // io.quarkiverse.reactive.messaging.nats.jetstream.client.mapper.SerializerImpl
ViewAwareSerializer implements Serializer {

    private final ObjectMapper objectMapper;

    public ViewAwareSerializer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public <T> byte[] toBytes(T payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T readValue(byte[] data, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
