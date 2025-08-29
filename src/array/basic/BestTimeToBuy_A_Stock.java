package array.basic;

public class BestTimeToBuy_A_Stock {
    public int maxProfit(int[] prices){
        int maxProfit = 0, minValue = Integer.MAX_VALUE;
        for (int price : prices) {
            if (price < minValue) minValue = price;
            else maxProfit = Math.max(maxProfit, price - minValue);
        }
        return maxProfit;
    }
}
