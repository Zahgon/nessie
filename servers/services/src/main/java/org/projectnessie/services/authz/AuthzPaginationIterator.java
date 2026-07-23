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
package org.projectnessie.services.authz;

import static com.google.common.collect.Sets.newHashSetWithExpectedSize;
import static java.util.Collections.emptyIterator;
import static java.util.Collections.emptyMap;
import static org.projectnessie.services.authz.BatchAccessChecker.throwForFailedChecks;
import com.google.common.collect.AbstractIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import org.projectnessie.versioned.paging.PaginationIterator;

public abstract class AuthzPaginationIterator<E> extends AbstractIterator<E> implements PaginationIterator<E> {

    private final PaginationIterator<E> source;

    private final Supplier<BatchAccessChecker> checkerSupplier;

    private final int checkBatchSize;

    private final Set<Check> initialChecks;

    private final Set<Check> succeededChecks;

    private final Set<Check> failedChecks;

    private Iterator<E> currentResult = emptyIterator();

    private E currentEntry;

    public AuthzPaginationIterator(PaginationIterator<E> source, Supplier<BatchAccessChecker> checkerSupplier, int checkBatchSize) {
        this.source = source;
        this.checkerSupplier = checkerSupplier;
        this.checkBatchSize = checkBatchSize;
        initialChecks = new HashSet<>();
        succeededChecks = new HashSet<>();
        failedChecks = new HashSet<>();
    }

    public AuthzPaginationIterator<E> initialCheck(Check initialCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Set<Check> checksForEntry(E entry);

    @Override
    protected final E computeNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String tokenForCurrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String tokenForEntry(E entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
