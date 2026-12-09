package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import java.util.ArrayList;
import java.util.List;

// Implements the list ADT using an ArrayList
// Used for Out to store the values produced by print statements
// A5: All methods are synchronized for thread safety
public class MyList<T> implements IList<T> {

    // Stores the elements of the list
    private ArrayList<T> list = new ArrayList<>();

    @Override
    public synchronized void add(T value) {
        // Adds an element to the end
        list.add(value);
    }

    @Override
    public synchronized T get(int index) throws ADTException {

        if (index < 0 || index >= list.size()) {

            throw new ADTException("Index out of bounds");
        }

        return list.get(index);
    }

    @Override
    public synchronized int size() {
        return list.size();
    }

    // A3: Returns the list elements for logging Out in their original order
    @Override
    public synchronized List<T> toList() {
        return new ArrayList<>(list);
    }

    @Override
    public synchronized String toString() {

        return list.toString();
    }
}