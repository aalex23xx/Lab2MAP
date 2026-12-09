package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import java.util.HashMap;
import java.util.Map;

// Implements the dictionary ADT using a HashMap
// store variable names and their values
// A5: All methods are synchronized for thread safety
public class MyDictionary<K, V> implements IDictionary<K, V> {

    private final Map<K, V> dictionary = new HashMap<>();

    @Override
    public synchronized boolean isDefined(K key) {
        // Checks if the key exists
        return dictionary.containsKey(key);
    }

    @Override
    public synchronized V lookup(K key) throws ADTException {

        if (!isDefined(key)) {
            throw new ADTException("key not found");
        }

        return dictionary.get(key);
    }

    @Override
    public synchronized void put(K key, V value) {
        // Add/replace key-value pair
        dictionary.put(key, value);
    }

    @Override
    public synchronized void update(K key, V value) throws ADTException {
        // Cannot update a key that does not exist
        if (!isDefined(key)) {
            throw new ADTException("key not found");
        }

        // Updates value
        dictionary.put(key, value);
    }

    //A3: remove a key and its value from the dictionary  for closing files in FileTable
    @Override
    public synchronized void remove(K key) throws ADTException {

        // Checks if the key exists
        if (!isDefined(key)) {
            throw new ADTException("key not found");
        }

        dictionary.remove(key);
    }

    //return a read-only copy of the dictionary for logging its contents
    @Override
    public synchronized Map<K, V> toMap() {
        return Map.copyOf(dictionary);
    }

    // A5: Creates an independent copy of the dictionary
    @Override
    public synchronized IDictionary<K, V> copy() {

        // A5: Creates a new dictionary
        MyDictionary<K, V> result = new MyDictionary<>();

        // A5: Copies all entries into the new dictionary
        result.dictionary.putAll(dictionary);

        return result;
    }

    @Override
    public synchronized String toString() {

        return dictionary.toString();
    }
}