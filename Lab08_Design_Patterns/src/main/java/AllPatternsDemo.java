public class AllPatternsDemo {
    public static void main(String[] args) {
        // Singleton: one shared database
        LibraryDatabase db = LibraryDatabase.getInstance();

        // Factory: create items without naming concrete classes
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("DVD", "The Matrix", "D-014");
        db.records.put("B-001", book.toString());
        db.records.put("D-014", dvd.toString());
        System.out.println("Database records: " + LibraryDatabase.getInstance().records.size());

        // Observer: two observers react to the same overdue event
        Loan loan = new Loan(dvd, "Aisha Khan");
        loan.addObserver((item, member) -> System.out.println("[EMAIL] " + member + ", '" + item + "' is overdue."));
        loan.addObserver((item, member) -> System.out.println("[SMS]   Overdue: " + item + " (" + item.getLoanPeriodDays() + "-day loan)"));
        loan.notifyOverdue();

        // Factory rejects unknown types
        try {
            LibraryItemFactory.createLibraryItem("vinyl", "Abbey Road", "V-001");
        } catch (IllegalArgumentException e) {
            System.out.println("Factory error: " + e.getMessage());
        }
    }
}
