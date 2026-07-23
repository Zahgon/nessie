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
package org.projectnessie.versioned.storage.jdbc2;

import static java.util.Collections.singleton;
import jakarta.annotation.Nonnull;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Set;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;
import org.projectnessie.versioned.storage.common.persist.CloseableIterator;
import org.projectnessie.versioned.storage.common.persist.Obj;
import org.projectnessie.versioned.storage.common.persist.ObjId;
import org.projectnessie.versioned.storage.common.persist.ObjType;
import org.projectnessie.versioned.storage.common.persist.Reference;

class Jdbc2Persist extends AbstractJdbc2Persist {

    private final Jdbc2Backend backend;

    Jdbc2Persist(Jdbc2Backend backend, StoreConfig config) {
        super(backend.databaseSpecific(), backend.fetchSize(), config);
        this.backend = backend;
    }

    @FunctionalInterface
    interface SQLRunnableException<R, E extends Exception> {

        R run(Connection conn) throws E;
    }

    @FunctionalInterface
    interface SQLRunnableExceptions<R, E1 extends Exception, E2 extends Exception> {

        R run(Connection conn) throws E1, E2;
    }

    @FunctionalInterface
    interface SQLRunnableVoid {

        void run(Connection conn);
    }

    private void withConnectionVoid(SQLRunnableVoid runnable) {
        withConnectionException(false, conn -> {
            runnable.run(conn);
            return null;
        });
    }

    private <R, E extends Exception> R withConnectionException(boolean readOnly, SQLRunnableException<R, E> runnable) throws E {
        try (Connection conn = backend.borrowConnection()) {
            boolean ok = false;
            R r;
            try {
                r = runnable.run(conn);
                ok = true;
            } finally {
                if (!readOnly) {
                    if (ok) {
                        conn.commit();
                    } else {
                        conn.rollback();
                    }
                }
            }
            return r;
        } catch (SQLException e) {
            throw unhandledSQLException(e);
        }
    }

    private <R, E1 extends Exception, E2 extends Exception> R withConnectionExceptions(SQLRunnableExceptions<R, E1, E2> runnable) throws E1, E2 {
        try (Connection conn = backend.borrowConnection()) {
            boolean ok = false;
            R r;
            try {
                r = runnable.run(conn);
                ok = true;
            } finally {
                if (ok) {
                    conn.commit();
                } else {
                    conn.rollback();
                }
            }
            return r;
        } catch (SQLException e) {
            throw unhandledSQLException(e);
        }
    }

    @Override
    public Reference fetchReference(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference[] fetchReferences(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference addReference(@Nonnull Reference reference) throws RefAlreadyExistsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference markReferenceAsDeleted(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public ObjType fetchObjType(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObj(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteObjs(@Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObj(@Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void upsertObjs(@Nonnull Obj[] objs) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteWithReferenced(@Nonnull Obj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteConditional(@Nonnull UpdateableObj obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void erase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
