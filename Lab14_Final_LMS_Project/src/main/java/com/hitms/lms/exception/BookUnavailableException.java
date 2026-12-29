package com.hitms.lms.exception;

/** Thrown when a book cannot be issued because no copies of it are available. */
public class BookUnavailableException extends Exception {

    /**
     * Creates the exception with a descriptive message.
     *
     * @param message explains which title is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
