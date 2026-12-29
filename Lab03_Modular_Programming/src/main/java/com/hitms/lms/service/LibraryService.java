package com.hitms.lms.service;

import java.util.Map;

/** Add / issue / return operations for the LMS (stock = title -> copies). */
public class LibraryService {

    /** Adds the given number of copies of a title to the stock. */
    public static void addBook(Map<String, Integer> stock, String title, int copies) {
        stock.merge(title, copies, Integer::sum);
    }

    /** Issues one copy; returns false if no copy is available. */
    public static boolean issueBook(Map<String, Integer> stock, String title) {
        int available = stock.getOrDefault(title, 0);
        if (available <= 0) {
            return false;
        }
        stock.put(title, available - 1);
        return true;
    }

    /** Returns one copy of a title back to the stock. */
    public static void returnBook(Map<String, Integer> stock, String title) {
        stock.merge(title, 1, Integer::sum);
    }
}
