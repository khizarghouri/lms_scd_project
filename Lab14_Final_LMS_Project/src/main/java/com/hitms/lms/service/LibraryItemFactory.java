package com.hitms.lms.service;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;

/** Factory that creates the correct LibraryItem subtype from a type name. */
public class LibraryItemFactory {

    /** Returns the correct LibraryItem subclass instance for itemType. */
    public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
        return switch (itemType.toLowerCase()) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
        };
    }
}
