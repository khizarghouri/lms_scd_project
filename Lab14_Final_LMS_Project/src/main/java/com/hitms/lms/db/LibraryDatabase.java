package com.hitms.lms.db;

import com.hitms.lms.model.LibraryItem;
import java.util.LinkedHashMap;
import java.util.Map;

/** A single, shared in-memory "connection" to the library catalogue (Singleton). */
public class LibraryDatabase {
    private static LibraryDatabase instance;
    private final Map<String, LibraryItem> records = new LinkedHashMap<>();

    private LibraryDatabase() { }

    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }

    public void register(String itemId, LibraryItem item) {
        records.put(itemId, item);
    }

    public int size() {
        return records.size();
    }
}
