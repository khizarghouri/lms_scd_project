package com.hitms.lms;

public class Main {
    public static void main(String[] args) throws BookUnavailableException {
        System.out.println("Remaining copies: " + LibraryService.issueBook(3, "Clean Code"));
    }
}
