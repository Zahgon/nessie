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
package org.projectnessie.services.rest.exceptions;

import jakarta.inject.Inject;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.ResponseBuilder;
import jakarta.ws.rs.ext.ExceptionMapper;
import java.util.function.Consumer;
import org.projectnessie.error.ErrorCode;
import org.projectnessie.error.NessieError;
import org.projectnessie.services.config.ExceptionConfig;
import org.projectnessie.services.rest.common.RestCommon;

/**
 * Code shared between concrete exception-mapper implementations.
 */
public abstract class BaseExceptionMapper<T extends Throwable> implements ExceptionMapper<T> {

    @Inject
    ExceptionConfig config;

    @Context
    HttpHeaders headers;

    protected Response buildBadRequestResponse(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response buildExceptionResponse(ErrorCode errorCode, String message, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response buildExceptionResponse(ErrorCode errorCode, String message, Exception e, boolean includeExceptionStackTrace, Consumer<ResponseBuilder> responseHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
