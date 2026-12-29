public class LmsCheck {
    public static void main(String[] args) throws Exception {
        LibraryService s = new LibraryService();
        System.out.println("addBook    -> " + s.addBook("Clean Code", 2));
        System.out.println("issueBook  -> " + s.issueBook("Clean Code"));
        System.out.println("returnBook -> " + s.returnBook("Clean Code"));
        System.out.println("Book loan days     : " + new Book("Clean Code", "B-001").getLoanPeriodDays());
        System.out.println("DVD loan days      : " + new DVD("The Matrix", "D-014").getLoanPeriodDays());
        System.out.println("Magazine loan days : " + new Magazine("Nat Geo", "M-102").getLoanPeriodDays());
    }
}
