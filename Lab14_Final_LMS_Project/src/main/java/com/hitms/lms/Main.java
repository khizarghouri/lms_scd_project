package com.hitms.lms;

import com.hitms.lms.db.LibraryDatabase;
import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Loan;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.service.FineCalculator;
import com.hitms.lms.service.LibraryItemFactory;
import com.hitms.lms.service.LibraryService;
import java.time.LocalDate;

/** Driver that demonstrates the complete Library Management System. */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Library Management System - Final Demo ===");

        // Singleton + Factory: one shared database, items created by type name
        LibraryDatabase db = LibraryDatabase.getInstance();
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        db.register("B-001", book);
        db.register("D-014", dvd);
        System.out.println("Items registered in database: " + db.size());

        // Add / issue / return workflow with error handling
        LibraryService service = new LibraryService();
        System.out.println("Added 2 copies of '" + book.getTitle() + "' -> " + service.addBook(book.getTitle(), 2));
        try {
            System.out.println("Issued one copy -> copies left: " + service.issueBook(book.getTitle()));
            System.out.println("Issued one copy -> copies left: " + service.issueBook(book.getTitle()));
            System.out.println("Issued one copy -> copies left: " + service.issueBook(book.getTitle()));
        } catch (BookUnavailableException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
        System.out.println("Returned one copy -> copies available: " + service.returnBook(book.getTitle()));

        // Observer: overdue notification with fine
        FineCalculator fines = new FineCalculator();
        Loan loan = new Loan(dvd, "Aisha Khan", LocalDate.of(2026, 11, 20));
        loan.addObserver(l -> System.out.println("[EMAIL] " + l.getMemberName() + ", please return '"
                + l.getItem() + "' - it is overdue."));
        loan.addObserver(l -> System.out.printf("[FINE]  %d days overdue (due %s) -> fine: $%.2f%n",
                l.getDaysOverdue(LocalDate.of(2026, 12, 7)), l.getDueDate(),
                fines.calculateFine(l.getDaysOverdue(LocalDate.of(2026, 12, 7)))));
        loan.notifyIfOverdue(LocalDate.of(2026, 12, 7));
        System.out.println("=== Demo complete ===");
    }
}
