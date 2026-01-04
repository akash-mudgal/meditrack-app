package com.airtribe.meditrack.util;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Generic DataStore for in-memory storage with serialization support.
 * Demonstrates Generics, Serialization, and thread-safety.
 * @param <T> the type of data to store
 */
public class DataStore<T extends Serializable> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private final Map<String, T> store;
    private final String storeName;
    
    /**
     * Constructor with thread-safe storage.
     */
    public DataStore(String storeName) {
        this.storeName = storeName;
        this.store = new ConcurrentHashMap<>();
    }
    
    /**
     * Add item to store.
     */
    public void add(String id, T item) {
        store.put(id, item);
    }
    
    /**
     * Get item from store.
     */
    public T get(String id) {
        return store.get(id);
    }
    
    /**
     * Remove item from store.
     */
    public T remove(String id) {
        return store.remove(id);
    }
    
    /**
     * Check if item exists.
     */
    public boolean contains(String id) {
        return store.containsKey(id);
    }
    
    /**
     * Get all items.
     */
    public Map<String, T> getAll() {
        return new HashMap<>(store); // Return defensive copy
    }
    
    /**
     * Get store size.
     */
    public int size() {
        return store.size();
    }
    
    /**
     * Clear all items.
     */
    public void clear() {
        store.clear();
    }
    
    /**
     * Save store to file.
     */
    public void saveToFile(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(this);
        }
    }
    
    /**
     * Load store from file.
     */
    @SuppressWarnings("unchecked")
    public static <T extends Serializable> DataStore<T> loadFromFile(String filePath) 
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (DataStore<T>) ois.readObject();
        }
    }
    
    /**
     * Get store name.
     */
    public String getStoreName() {
        return storeName;
    }
    
    @Override
    public String toString() {
        return "DataStore{" +
                "storeName='" + storeName + '\'' +
                ", size=" + store.size() +
                '}';
    }
}
