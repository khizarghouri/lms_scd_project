public class Magazine extends LibraryItem {
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    // Magazines can be borrowed for 3 days
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
