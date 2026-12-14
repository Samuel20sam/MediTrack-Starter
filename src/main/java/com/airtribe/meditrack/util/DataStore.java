package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.MedicalEntity;
import com.airtribe.meditrack.exception.InvalidDataException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * A generic in-memory store, one per entity type: {@code DataStore<Patient>}, {@code DataStore<Doctor>}
 * and so on.
 *
 * <p>The type parameter is <b>bounded</b> ({@code T extends MedicalEntity}), so the store can call
 * {@link MedicalEntity#getId()} on any item. Items are kept in a {@link LinkedHashMap} keyed by ID,
 * which gives fast lookups and keeps insertion order.</p>
 *
 * <p>Every method is {@code synchronized} because the background reminder thread reads appointments
 * while the console thread changes them. Lists returned are copies, so callers can never change the
 * store by accident.</p>
 *
 * @param <T> the entity type
 */
public class DataStore<T extends MedicalEntity> implements Iterable<T> {

    private String entityName;
    private final Map<Integer, T> items = new LinkedHashMap<>();

    /**
     * Creates an empty store.
     *
     * @param entityName used in messages, for example "patient"
     */
    public DataStore(String entityName) {
        // TODO: implement this constructor
    }

    /**
     * Adds an item. Its ID must not be in the store yet.
     *
     * @param item the item to add
     */
    public synchronized void add(T item) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.add");
    }

    /**
     * {@return the item, or an empty Optional}
     *
     * @param id the ID to look up
     */
    public synchronized Optional<T> findById(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.findById");
    }

    /**
     * {@return true if an item has this ID}
     *
     * @param id the ID to look up
     */
    public synchronized boolean contains(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.contains");
    }

    /** {@return a copy of all items, in insertion order} */
    public synchronized List<T> findAll() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.findAll");
    }

    /**
     * Returns the items that pass a test. The wildcard {@code ? super T} lets a
     * {@code Predicate<MedicalEntity>} be used for a {@code DataStore<Patient>}.
     *
     * @param condition the test
     * @return a new list with the matching items
     */
    public synchronized List<T> findAll(Predicate<? super T> condition) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.findAll");
    }

    /**
     * Removes the item with this ID.
     *
     * @param id the ID
     * @return the removed item, or an empty Optional if there was none
     */
    public synchronized Optional<T> remove(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.remove");
    }

    /**
     * Removes every item that passes a test. Uses an explicit {@link Iterator}, because removing from
     * a collection inside a for-each loop throws {@code ConcurrentModificationException}, while
     * {@link Iterator#remove()} is the safe way.
     *
     * @param condition the test
     * @return how many items were removed
     */
    public synchronized int removeIf(Predicate<? super T> condition) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.removeIf");
    }

    /**
     * Replaces the whole content in one step. Duplicate IDs are checked first, so on error the store is
     * left unchanged.
     *
     * @param newItems the new content
     */
    public synchronized void replaceAll(Collection<? extends T> newItems) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.replaceAll");
    }

    /** {@return the highest ID in the store, or 0 if it is empty} */
    public synchronized int maxId() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.maxId");
    }

    /** {@return the number of items} */
    public synchronized int size() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.size");
    }

    /** {@return true if the store is empty} */
    public synchronized boolean isEmpty() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.isEmpty");
    }

    /** Removes everything. */
    public synchronized void clear() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.clear");
    }

    /** {@return the entity name used in messages} */
    public String getEntityName() {
        return entityName;
    }

    /**
     * Iterates over a snapshot of the items, so a for-each loop over the store is safe even if another
     * thread changes it meanwhile.
     *
     * @return an iterator over a copy of the items
     */
    @Override
    public Iterator<T> iterator() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DataStore.iterator");
    }
}
