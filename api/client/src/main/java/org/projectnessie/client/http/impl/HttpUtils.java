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
package org.projectnessie.client.http.impl;

import static java.nio.charset.StandardCharsets.UTF_8;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;
import java.net.URI;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.projectnessie.client.http.impl.HttpHeaders.HttpHeader;

/**
 * Utility methods for HTTP clients.
 *
 * <p>This class should only be used by Nessie HTTP client implementations.
 */
public final class HttpUtils {

    public static final String GZIP = "gzip";

    public static final String DEFLATE = "deflate";

    public static final String GZIP_DEFLATE = GZIP + ";q=1.0, " + DEFLATE + ";q=0.9";

    public static final String HEADER_ACCEPT = "Accept";

    public static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";

    public static final String HEADER_CONTENT_ENCODING = "Content-Encoding";

    public static final String HEADER_CONTENT_TYPE = "Content-Type";

    private HttpUtils() {
    }

    @FormatMethod
    public static void checkArgument(boolean expression, @FormatString String msg, Object... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String checkNonNullTrim(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyHeaders(HttpHeaders headers, URLConnection con) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> parseQueryString(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isHttpUri(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
