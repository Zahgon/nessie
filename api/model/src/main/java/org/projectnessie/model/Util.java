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
package org.projectnessie.model;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.projectnessie.model.types.ContentTypes;
import org.projectnessie.model.types.RepositoryConfigTypes;

final class Util {

    private static final char DOT = '.';

    private static final char STAR = '*';

    private static final char SLASH = '/';

    private static final char BACKSLASH = '\\';

    private static final char PERCENT = '%';

    private static final char ESCAPE_FOR_DOT = '.';

    private static final char ESCAPE_FOR_STAR = '*';

    private static final char ESCAPE_FOR_SLASH = '{';

    private static final char ESCAPE_FOR_BACKSLASH = '}';

    private static final char ESCAPE_FOR_PERCENT = '[';

    private static final String ESCAPE_STRING_FOR_DOT = "" + STAR + ESCAPE_FOR_DOT;

    private static final String ESCAPE_STRING_FOR_STAR = "" + STAR + ESCAPE_FOR_STAR;

    private static final String ESCAPE_STRING_FOR_SLASH = "" + STAR + ESCAPE_FOR_SLASH;

    private static final String ESCAPE_STRING_FOR_BACKSLASH = "" + STAR + ESCAPE_FOR_BACKSLASH;

    private static final String ESCAPE_STRING_FOR_PERCENT = "" + STAR + ESCAPE_FOR_PERCENT;

    private Util() {
    }

    public static final int FIRST_ALLOWED_KEY_CHAR = 0x20;

    public static final char ZERO_BYTE = '\u0000';

    public static final char GROUP_SEPARATOR = '\u001D';

    public static final char URL_PATH_SEPARATOR = SLASH;

    public static final String DOT_STRING = ".";

    public static final char REF_HASH_SEPARATOR = '@';

    public static List<String> fromPathString(String encoded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<String> fromPathStringEscaped(List<String> elements, String encoded) {
        int l = encoded.length();
        StringBuilder e = new StringBuilder();
        for (int i = 1; i < l; i++) {
            char c = encoded.charAt(i);
            switch(c) {
                case DOT ->
                    {
                        elements.add(e.toString());
                        e.setLength(0);
                    }
                case STAR ->
                    {
                        i++;
                        if (i == l) {
                            throw new IllegalArgumentException("Illegal escaping sequence at the end of encoded path: " + encoded);
                        }
                        c = encoded.charAt(i);
                        switch(c) {
                            case ESCAPE_FOR_DOT:
                                e.append(DOT);
                                break;
                            case ESCAPE_FOR_SLASH:
                                e.append(SLASH);
                                break;
                            case ESCAPE_FOR_BACKSLASH:
                                e.append(BACKSLASH);
                                break;
                            case ESCAPE_FOR_PERCENT:
                                e.append(PERCENT);
                                break;
                            case ESCAPE_FOR_STAR:
                                e.append(STAR);
                                break;
                            default:
                                throw new IllegalArgumentException("Illegal escaping sequence *" + c + " in encoded path: " + encoded);
                        }
                    }
                default ->
                    e.append(c);
            }
        }
        if (!e.isEmpty()) {
            elements.add(e.toString());
        }
        return elements;
    }

    public static String toPathString(List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toPathStringEscaped(List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toCanonicalString(List<String> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toPathStringEscaped(List<String> elements, StringBuilder sb) {
        for (String element : elements) {
            sb.append(DOT);
            int l = element.length();
            for (int i = 0; i < l; i++) {
                char c = element.charAt(i);
                switch(c) {
                    case DOT ->
                        sb.append(ESCAPE_STRING_FOR_DOT);
                    case SLASH ->
                        sb.append(ESCAPE_STRING_FOR_SLASH);
                    case BACKSLASH ->
                        sb.append(ESCAPE_STRING_FOR_BACKSLASH);
                    case PERCENT ->
                        sb.append(ESCAPE_STRING_FOR_PERCENT);
                    case STAR ->
                        sb.append(ESCAPE_STRING_FOR_STAR);
                    default ->
                        sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    private static String toPathStringCanonical(List<String> elements, StringBuilder sb) {
        for (String element : elements) {
            sb.append(DOT);
            int l = element.length();
            for (int i = 0; i < l; i++) {
                char c = element.charAt(i);
                switch(c) {
                    case DOT ->
                        sb.append(ESCAPE_STRING_FOR_DOT);
                    case STAR ->
                        sb.append(ESCAPE_STRING_FOR_STAR);
                    default ->
                        sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    public static String toPathStringRef(String name, String hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isHexChar(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
    }

    static final class ContentTypeDeserializer extends JsonDeserializer<Content.Type> {

        @Override
        public Content.Type deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ContentTypeSerializer extends JsonSerializer<Content.Type> {

        @Override
        public void serialize(Content.Type value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ContentTypeDeserializer3 extends tools.jackson.databind.ValueDeserializer<Content.Type> {

        @Override
        public Content.Type deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ContentTypeSerializer3 extends tools.jackson.databind.ValueSerializer<Content.Type> {

        @Override
        public void serialize(Content.Type value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext serializers) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepositoryConfigTypeDeserializer extends JsonDeserializer<RepositoryConfig.Type> {

        @Override
        public RepositoryConfig.Type deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepositoryConfigTypeSerializer extends JsonSerializer<RepositoryConfig.Type> {

        @Override
        public void serialize(RepositoryConfig.Type value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepositoryConfigTypeDeserializer3 extends tools.jackson.databind.ValueDeserializer<RepositoryConfig.Type> {

        @Override
        public RepositoryConfig.Type deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepositoryConfigTypeSerializer3 extends tools.jackson.databind.ValueSerializer<RepositoryConfig.Type> {

        @Override
        public void serialize(RepositoryConfig.Type value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext serializers) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DurationSerializer extends StdSerializer<Duration> {

        public DurationSerializer() {
            this(Duration.class);
        }

        protected DurationSerializer(Class<Duration> t) {
            super(t);
        }

        @Override
        public void serialize(Duration value, JsonGenerator gen, SerializerProvider provider) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DurationDeserializer extends StdDeserializer<Duration> {

        public DurationDeserializer() {
            this(null);
        }

        protected DurationDeserializer(Class<?> vc) {
            super(vc);
        }

        @Override
        public Duration deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DurationSerializer3 extends tools.jackson.databind.ValueSerializer<Duration> {

        @Override
        public void serialize(Duration value, tools.jackson.core.JsonGenerator gen, tools.jackson.databind.SerializationContext provider) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DurationDeserializer3 extends tools.jackson.databind.ValueDeserializer<Duration> {

        @Override
        public Duration deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) throws tools.jackson.core.JacksonException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
