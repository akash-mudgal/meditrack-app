package com.airtribe.meditrack.interfaces;

import java.util.List;

/**
 * Interface for entities that support searching functionality.
 * @param <T> the type of entity
 */
public interface Searchable<T> {
    
    /**
     * Search by name.
     * @param name the name to search for
     * @return list of matching entities
     */
    List<T> searchByName(String name);
    
    /**
     * Search by ID.
     * @param id the ID to search for
     * @return the entity with matching ID, or null if not found
     */
    T searchById(String id);
}
