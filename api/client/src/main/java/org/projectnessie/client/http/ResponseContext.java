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
package org.projectnessie.client.http;

import jakarta.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

/**
 * Interface for the important parts of a response. This is created after executing the request.
 */
public interface ResponseContext {

    /**
     * Get the status of the response.
     */
    Status getStatus();

    /**
     * Get the input stream for the response. Returns null if the response did not contain any
     * readable entity.
     *
     * @implSpec Calling this method multiple times should return the same input stream.
     */
    @Nullable
    InputStream getInputStream() throws IOException;

    default boolean isJsonCompatibleResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getContentType();

    URI getRequestedUri();

    default void close(Exception error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
