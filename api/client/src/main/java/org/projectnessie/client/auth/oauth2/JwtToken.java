/*
 * Copyright (C) 2023 Dremio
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
package org.projectnessie.client.auth.oauth2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.time.Instant;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;

/**
 * A minimal representation of a JWT token, as defined in <a
 * href="https://datatracker.ietf.org/doc/html/rfc7519">RFC 7519</a>.
 *
 * <p>The current implementation only supports extracting the payload claims. It does not decode nor
 * validate the header and the signature. It is not particularly efficient, but is suitable for
 * access by multiple threads.
 */
class JwtToken {

    public static final String EXP_CLAIM = "exp";

    public static final String ISS_CLAIM = "iss";

    public static final String SUB_CLAIM = "sub";

    public static final String AUD_CLAIM = "aud";

    public static final String NBF_CLAIM = "nbf";

    public static final String IAT_CLAIM = "iat";

    public static final String JTI_CLAIM = "jti";

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static JwtToken parse(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final JsonNode payload;

    private final ConcurrentMap<String, Object> claims;

    private JwtToken(JsonNode payload) {
        this.payload = payload;
        claims = new ConcurrentHashMap<>();
    }

    public JsonNode getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getIssuer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getSubject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getAudience() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getExpirationTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getNotBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getIssuedAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String payloadFieldValueTextual(String field) {
        return payloadFieldValue(field, JsonNode::isTextual, JsonNode::asText);
    }

    private Instant payloadFieldValueInstant(String field) {
        return payloadFieldValue(field, JsonNode::canConvertToLong, node -> Instant.ofEpochSecond(node.asLong()));
    }

    private <T> T payloadFieldValue(String field, Predicate<JsonNode> tester, Function<JsonNode, T> mapper) {
        JsonNode value = payload.get(field);
        if (value == null || value.isNull() || !tester.test(value)) {
            return null;
        }
        return mapper.apply(value);
    }
}
