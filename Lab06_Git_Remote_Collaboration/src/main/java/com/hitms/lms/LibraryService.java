package com.hitms.lms;

public class LibraryService {

    // Issues one copy of the given title; throws BookUnavailableException
    // if no copies are left in the catalogue.
    public static int issueBook(int availableCopies, String title) throws BookUnavailableException {
        if (availableCopies <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        return availableCopies - 1;
    }
}
