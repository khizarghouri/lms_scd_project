package com.hitms.lms;

public class LibraryService {

    /**
     * Returns the copy count after issuing one copy of title.
     * @throws BookUnavailableException if no copies are available.
     */
    public static int issueBook(int availableCopies, String title) throws BookUnavailableException {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty.");
        }
        if (availableCopies <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        return availableCopies - 1;
    }

    /** Looks up a member name by ID; returns null if the member does not exist. */
    public static String findMemberById(java.util.Map<Integer, String> members, int id) {
        return members.get(id);
    }
}
