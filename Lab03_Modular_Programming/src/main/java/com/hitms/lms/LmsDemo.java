package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;
import com.hitms.lms.service.LibraryService;
import com.hitms.lms.util.LibraryUtils;

public class LmsDemo {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        String title = LibraryUtils.formatTitle("  clean CODE ");
        LibraryService.addBook(stock, title, 2);
        System.out.println("Issue 1: " + LibraryService.issueBook(stock, title));
        System.out.println("Issue 2: " + LibraryService.issueBook(stock, title));
        System.out.println("Issue 3: " + LibraryService.issueBook(stock, title));
        LibraryService.returnBook(stock, title);
        System.out.println("Copies of '" + title + "' now: " + stock.get(title));
    }
}
