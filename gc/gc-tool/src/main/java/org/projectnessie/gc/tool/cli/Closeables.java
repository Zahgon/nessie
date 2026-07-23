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
package org.projectnessie.gc.tool.cli;

import java.util.ArrayList;
import java.util.List;

public final class Closeables implements AutoCloseable {

    private final List<AutoCloseable> autoCloseables = new ArrayList<>();

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends AutoCloseable> T add(T autoCloseable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T maybeAdd(T maybeAutoCloseable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
