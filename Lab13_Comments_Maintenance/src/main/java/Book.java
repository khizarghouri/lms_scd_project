public class Book extends LibraryItem {
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    // Books can be borrowed for 14 days
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
