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
package org.projectnessie.versioned.storage.common.persist;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.projectnessie.versioned.storage.common.config.StoreConfig;
import org.projectnessie.versioned.storage.common.exceptions.ObjNotFoundException;
import org.projectnessie.versioned.storage.common.exceptions.ObjTooLargeException;
import org.projectnessie.versioned.storage.common.exceptions.RefAlreadyExistsException;
import org.projectnessie.versioned.storage.common.exceptions.RefConditionFailedException;
import org.projectnessie.versioned.storage.common.exceptions.RefNotFoundException;
import org.projectnessie.versioned.storage.common.logic.ReferenceLogic;
import org.projectnessie.versioned.storage.common.objtypes.UpdateableObj;

/**
 * Low-level storage layer interface providing <em>low-level</em> functionality to manage references
 * and objects.
 *
 * <p>References should be managed (created, deleted, re-assigned) via {@link ReferenceLogic}.
 */
public interface Persist {

    default int hardObjectSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int effectiveIndexSegmentSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int effectiveIncrementalIndexSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    String name();

    @Nonnull
    StoreConfig config();

    // References
    /**
     * Low-level, atomically persists the given reference.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     *
     * @throws RefAlreadyExistsException if a reference with the same name already exists
     */
    @Nonnull
    Reference addReference(@Nonnull Reference reference) throws RefAlreadyExistsException;

    /**
     * Low-level, atomically marks the given reference as deleted, if it exists.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     *
     * @return if the reference exists and if the current persisted reference is not marked as {@link
     *     Reference#deleted()} and equal to {@code reference}, return the reference object marked as
     *     {@link Reference#deleted()}. Returns {@code null} otherwise.
     * @throws RefNotFoundException if a reference with the same name does not exist
     * @throws RefConditionFailedException if the existing reference is already deleted its pointer is
     *     different
     */
    @Nonnull
    Reference markReferenceAsDeleted(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException;

    /**
     * Low-level, atomically deletes the given reference from the database, if {@link
     * Reference#deleted()} is {@code true} and equal to {@code reference}.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     *
     * @throws RefNotFoundException if a reference with the same name does not exist
     * @throws RefConditionFailedException if the existing reference is not marked as deleted or its
     *     pointer is different
     */
    void purgeReference(@Nonnull Reference reference) throws RefNotFoundException, RefConditionFailedException;

    /**
     * Low-level, atomically updates the given reference's {@link Reference#pointer()} to the new
     * value, if and only if the current persisted reference is not marked as {@link
     * Reference#deleted()} and equal to {@code reference}.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     *
     * @return the updated {@link Reference}, if the reference exists, is not marked as {@link
     *     Reference#deleted() deleted} and the {@link Reference#pointer()} update succeeded.
     * @throws RefNotFoundException if a reference with the same name does not exist
     * @throws RefConditionFailedException if the existing reference is marked as deleted or its
     *     pointer is different
     */
    @Nonnull
    Reference updateReferencePointer(@Nonnull Reference reference, @Nonnull ObjId newPointer) throws RefNotFoundException, RefConditionFailedException;

    /**
     * Low-level, find a reference.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     *
     * <p>This function leverages the references-cache, if enabled, and must only be used for read
     * operations. Updating operations must use {@link #fetchReferenceForUpdate(String)}.
     *
     * <p>Database specific implementations of {@link Persist} must implement this function, without
     * caching.
     *
     * @return the reference or {@code null}, if it does not exist
     */
    @Nullable
    Reference fetchReference(@Nonnull String name);

    @Nullable
    default Reference fetchReferenceForUpdate(@Nonnull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Like {@link #fetchReference(String)}, but finds multiple references by name at once, leveraging
     * bulk queries against databases.
     *
     * <p>Non-existing references are returned as {@code null} elements in the returned array.
     *
     * <p>This function leverages the references-cache, if enabled, and must only be used for read
     * operations. Updating operations must use {@link #fetchReferencesForUpdate(String[])}.
     *
     * <p>Database specific implementations of {@link Persist} must implement this function, without
     * caching.
     *
     * <p><em>Do not use this function from service implementations, use {@link ReferenceLogic}
     * instead!</em>
     */
    @Nonnull
    Reference[] fetchReferences(@Nonnull String[] names);

    @Nonnull
    default Reference[] fetchReferencesForUpdate(@Nonnull String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Objects
    @Nonnull
    default Obj fetchObj(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Obj getImmediate(@Nonnull ObjId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    default <T extends Obj> T fetchTypedObj(@Nonnull ObjId id, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    default ObjType fetchObjType(@Nonnull ObjId id) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    default Obj[] fetchObjs(@Nonnull ObjId[] ids) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    default <T extends Obj> T[] fetchTypedObjs(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass) throws ObjNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Obj[] fetchObjsIfExist(@Nonnull ObjId[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Same as {@link #fetchTypedObjs(ObjId[], ObjType, Class)}, but returns {@code null} for objects
     * that do not exist instead of throwing an {@link ObjNotFoundException}.
     *
     * @param ids IDs of the objects to fetch.
     * @param type The expected type of objects to fetch. Can be {@code null}, meaning that any object
     *     type is fine, must use {@code typeClass=Obj.class}.
     * @param typeClass The Java type that corresponds to {@code type}. Must not be {@code null}, use
     *     {@code Obj.class} for "any" object type in combination with {@code type=null}.
     */
    <T extends Obj> T[] fetchTypedObjsIfExist(@Nonnull ObjId[] ids, ObjType type, @Nonnull Class<T> typeClass);

    default boolean storeObj(@Nonnull Obj obj) throws ObjTooLargeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stores the given object as a new record, variant of {@link #storeObj(Obj)} that explicitly
     * allows ignoring soft object/attribute size restrictions.
     *
     * <p>This is a very low level persist operation. Prefer the persist operations on the various
     * logic interfaces to ensure a stable and deterministic ID generation.
     *
     * @param obj the object to store
     * @param ignoreSoftSizeRestrictions whether to explicitly ignore soft size restrictions, use
     *     {@code false}, if in doubt
     * @return {@code true}, if the object was stored as a new record or {@code false} if an object
     *     with the same ID already exists.
     * @throws ObjTooLargeException thrown when a hard database row/item size limit has been hit, or,
     *     if {@code ignoreSoftSizeRestrictions} is {@code false}, a "soft" size restriction in {@link
     *     #config()}
     * @see #storeObjs(Obj[])
     */
    boolean storeObj(@Nonnull Obj obj, boolean ignoreSoftSizeRestrictions) throws ObjTooLargeException;

    /**
     * Like {@link #storeObj(Obj)}, but stores multiple objects at once.
     *
     * <p>Providing the same ID multiple times via the {@code objs} to store is not supported.
     * Implementations may or may not fail, the behavior is undefined in this case.
     *
     * <p>In case an object failed to be stored, it is undefined whether other objects have been
     * stored or not.
     *
     * @param objs array with {@link Obj}s to store. {@code null} array elements are legal, the
     *     corresponding elements in the returned array will be {@code false}.
     * @return an array with {@code boolean}s indicating whether the corresponding objects were
     *     created ({@code true}) or already present ({@code false}), see {@link #storeObj(Obj)}
     * @throws ObjTooLargeException thrown when a hard database row/item size limit has been hit, or a
     *     "soft" size restriction in {@link #config()}
     * @see #storeObj(Obj)
     */
    @Nonnull
    boolean[] storeObjs(@Nonnull Obj[] objs) throws ObjTooLargeException;

    void deleteObj(@Nonnull ObjId id);

    /**
     * Deletes multiple objects.
     *
     * <p>In case an object failed to be deleted, it is undefined whether other objects have been
     * deleted or not.
     *
     * @param ids array with {@link ObjId}s to delete. {@code null} array elements are legal.
     */
    void deleteObjs(@Nonnull ObjId[] ids);

    /**
     * Deletes the given object, if its {@link Obj#referenced()} value is equal to the persisted
     * object's value. Since a caching {@link Persist} does not guarantee that the {@link
     * Obj#referenced()} value is up-to-date, callers must ensure that they read the uncached object
     * state, for example via a {@link #scanAllObjects(Set)}.
     */
    boolean deleteWithReferenced(@Nonnull Obj obj);

    /**
     * Deletes the object, if the current state in the database is equal to the given state, comparing
     * the {@link UpdateableObj#versionToken()}.
     *
     * @return {@code true}, if the conditional delete succeeded.
     */
    boolean deleteConditional(@Nonnull UpdateableObj obj);

    /**
     * Updates the object, if the current state in the database is equal to the {@code expected}
     * state, comparing the {@link UpdateableObj#versionToken()}.
     *
     * @return {@code true}, if the conditional update succeeded.
     */
    boolean updateConditional(@Nonnull UpdateableObj expected, @Nonnull UpdateableObj newValue) throws ObjTooLargeException;

    /**
     * Updates an existing object or inserts it as a new object, used only for maintenance operations,
     * never for production code. The "user facing semantics" of an object <em>must not</em> change.
     *
     * @see #upsertObjs (Obj[])
     * @throws ObjTooLargeException thrown when a hard database row/item size limit has been hit
     */
    void upsertObj(@Nonnull Obj obj) throws ObjTooLargeException;

    /**
     * Updates existing objects or inserts those as a new objects, used only for maintenance
     * operations, never for production code. The "user facing semantics" of an object <em>must
     * not</em> change.
     *
     * <p>In case an object failed to be updated, it is undefined whether other objects have been
     * updated or not.
     *
     * @param objs array with {@link Obj}s to upsert. {@code null} array elements are legal.
     * @see #upsertObj( Obj)
     */
    void upsertObjs(@Nonnull Obj[] objs) throws ObjTooLargeException;

    /**
     * Returns an iterator over all objects that match the given predicate.
     *
     * <p>The returned iterator can hold a reference to database resources, like a JDBC connection +
     * statement + result set, or a RocksDB iterator, etc. This means, that extra care must be taken
     * to close the iterator in every case - at best using a try-finally.
     *
     * <p>It is possible that databases have to scan all rows/items in the tables/collections, which
     * can lead to a <em>very</em> long runtime of this method.
     *
     * @param returnedObjTypes if empty, all object types are returned, otherwise only the given
     *     object types will be returned
     * @return iterator over all objects, must be closed
     */
    @Nonnull
    CloseableIterator<Obj> scanAllObjects(@Nonnull Set<ObjType> returnedObjTypes);

    /**
     * Erases the whole repository.
     *
     * <p>It is possible that databases have to scan all rows/items in the tables/collections, which
     * can lead to a <em>very</em> long runtime of this method.
     */
    void erase();

    default boolean isCaching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
