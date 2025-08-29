package array.medium;

public class BestTimeToBuyStock_II {
    public static void main(String[] args) {
        int[] prices = {1,2,3,4,5};
        System.out.println("Max Profit: " + new BestTimeToBuyStock_II().maxProfit(prices));
    }

    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }
}
