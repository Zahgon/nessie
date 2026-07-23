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

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.congocc.core.BNFProduction;
import org.congocc.core.Expansion;
import org.congocc.core.Grammar;
import org.congocc.core.LexerData;
import org.congocc.core.NonTerminal;
import org.congocc.core.RegularExpression;
import org.congocc.parser.Node;
import org.congocc.parser.Token;
import org.congocc.parser.tree.BaseNode;
import org.congocc.parser.tree.Delimiter;
import org.congocc.parser.tree.Identifier;
import org.congocc.parser.tree.Operator;
import org.congocc.parser.tree.RegexpStringLiteral;
import org.congocc.parser.tree.Terminal;

public class Syntax {

    private final Grammar grammar;

    private final Map<String, String> stringLiterals;

    private final String level;

    /**
     * Intentionally hard coded and short so that lines on the website do not break.
     */
    private static final int SPLIT_LINE_LENGTH = 60;

    public Syntax(Path grammarFile, Map<String, String> preprocessorSymbols) throws IOException {
        this.grammar = new Grammar(null, "java", 17, false, preprocessorSymbols);
        this.level = "    ";
        grammar.parse(grammarFile, true);
        grammar.doSanityChecks();
        grammar.generateLexer();
        LexerData lexerData = grammar.getLexerData();
        stringLiterals = new HashMap<>();
        for (RegularExpression orderedNamedToken : lexerData.getOrderedNamedTokens()) {
            if (orderedNamedToken instanceof RegexpStringLiteral regexpStringLiteral) {
                String literalString = regexpStringLiteral.getLiteralString();
                if (literalString != null) {
                    stringLiterals.put(regexpStringLiteral.getLabel(), regexpStringLiteral.getLiteralString());
                }
            }
        }
    }

    public Grammar getGrammar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(BNFProduction production, SyntaxPrinter syntaxPrinter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * The following is a full refactor of the first variant, which produced too many line breaks
   * and indention was not always correct or at least misleading.
   *
   * It basically first produces a sequence of `Obj` items (can be `Element` or `Coll`(ection)).
   * Collections are flattened as soon as possible.
   *
   * Then calculate the rendered length in "characters", if that's above the hard coded limit,
   * then break the first inner collection into multiple lines, keeping adjacent keywords together.
   */
    abstract static class Obj {

        abstract void print(SyntaxPrinter syntaxPrinter);

        abstract int length();
    }

    static class Newline extends Obj {

        final Coll coll;

        final String indent;

        Newline(Coll coll, String indent) {
            this.coll = coll;
            this.indent = indent;
        }

        @Override
        int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void print(SyntaxPrinter syntaxPrinter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class Coll extends Obj {

        final List<Obj> children = new ArrayList<>();

        final List<String> pre = new ArrayList<>();

        final List<String> post = new ArrayList<>();

        Coll(String pre, String post) {
            if (!pre.isEmpty()) {
                this.pre.add(pre);
            }
            if (!post.isEmpty()) {
                this.post.add(post);
            }
        }

        @Override
        void print(SyntaxPrinter syntaxPrinter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void maybeSplit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void collectFrom(Node prod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean noPrePost() {
            return this.pre.isEmpty() && this.post.isEmpty();
        }

        void maybeAdd(SyntaxPrinter.Type type, String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Element extends Obj {

        final SyntaxPrinter.Type type;

        final String text;

        public Element(SyntaxPrinter.Type type, String text) {
            this.type = type;
            this.text = text;
        }

        @Override
        void print(SyntaxPrinter syntaxPrinter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
