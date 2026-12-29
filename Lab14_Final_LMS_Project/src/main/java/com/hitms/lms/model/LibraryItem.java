package com.hitms.lms.model;

/** A borrowable item in the library (base class of Book, DVD and Magazine). */
public abstract class LibraryItem {
    protected final String title;
    protected final String itemId;

    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    /** Returns the number of days this item type may be borrowed for. */
    public abstract int getLoanPeriodDays();

    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}
