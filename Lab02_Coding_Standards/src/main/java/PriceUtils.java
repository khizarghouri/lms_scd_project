public class PriceUtils {

    /**
     * Returns the sum of a list of item prices.
     *
     * @param prices the item prices
     * @return the total of all prices
     */
    public static double total(double[] prices) {
        double sum = 0;
        for (double price : prices) {
            sum += price; // accumulate running total
        }
        return sum;
    }

    /**
     * Returns the average of a list of item prices.
     *
     * @param prices the item prices
     * @return the mean price
     */
    public static double average(double[] prices) {
        return total(prices) / prices.length;
    }

    public static void main(String[] args) {
        double[] prices = {250.0, 499.5, 120.5};
        System.out.println("Total   : " + total(prices));
        System.out.println("Average : " + average(prices));
    }
}
