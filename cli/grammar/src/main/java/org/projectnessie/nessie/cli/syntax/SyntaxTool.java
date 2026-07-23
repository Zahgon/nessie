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
package org.projectnessie.nessie.cli.syntax;

import static org.jline.utils.AttributedStyle.CYAN;
import static org.jline.utils.AttributedStyle.GREEN;
import static org.jline.utils.AttributedStyle.RED;
import static org.jline.utils.AttributedStyle.YELLOW;
import com.google.common.annotations.VisibleForTesting;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.congocc.core.BNFProduction;
import org.jline.utils.AttributedCharSequence;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.projectnessie.nessie.cli.grammar.Token;

/**
 * Used to generate resource files for Nessie-CLI online help and include files for the
 * projectnessie.org site.
 */
public class SyntaxTool {

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @VisibleForTesting
    static List<Token.TokenType> leadingTokens(String name) throws ClassNotFoundException, IllegalAccessException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Map<SyntaxPrinter.Type, AttributedStyle> ansiStyleMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final String MARKDOWN_ESCAPES = "\\`*_{}[]<>#+-.!";

    static String syntaxAsMarkdown(List<Token.TokenType> leadingTokens, Syntax syntax, BNFProduction production) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String syntaxAsAnsi(List<Token.TokenType> leadingTokens, Syntax syntax, BNFProduction production, Map<SyntaxPrinter.Type, AttributedStyle> styleMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String syntaxAsPlain(List<Token.TokenType> leadingTokens, Syntax syntax, BNFProduction production) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String syntaxReferences(Syntax syntax, BNFProduction production) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
