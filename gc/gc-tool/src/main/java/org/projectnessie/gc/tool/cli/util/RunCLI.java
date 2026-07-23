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
package org.projectnessie.gc.tool.cli.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.List;
import org.projectnessie.gc.tool.cli.CLI;

/**
 * Helper class for tests.
 */
public final class RunCLI {

    private final String[] args;

    private final int exitCode;

    private final String out;

    private final String err;

    public RunCLI(int exitCode, String out, String err, String[] args) {
        this.args = args;
        this.exitCode = exitCode;
        this.out = out;
        this.err = err;
    }

    public int getExitCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RunCLI run(List<String> args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RunCLI run(String... args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
