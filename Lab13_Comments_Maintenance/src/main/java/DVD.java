public class DVD extends LibraryItem {
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    // DVD loan period: 7 days
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
