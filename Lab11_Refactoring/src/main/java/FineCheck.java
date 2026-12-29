public class FineCheck {
    public static void main(String[] args) {
        OldFineCalculator before = new OldFineCalculator();
        FineCalculator after = new FineCalculator();
        int[] samples = {0, 3, 5, 6, 10, 25, 45, 46, 60};
        System.out.println("daysOverdue   old fine   new fine");
        for (int days : samples) {
            System.out.printf("%11d   %8.2f   %8.2f%n", days, before.calculateFine(days), after.calculateFine(days));
        }
        int mismatches = 0;
        for (int days = 0; days <= 1000; days++) {
            if (before.calculateFine(days) != after.calculateFine(days)) {
                mismatches++;
            }
        }
        System.out.println("Checked 0..1000 days, behaviour differences: " + mismatches);
    }
}
