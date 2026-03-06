package dynamicprogramming;

// Maximize profit
public class BuySellStock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i=0;i<prices.length;i++) {
            if(prices[i]< minPrice) {
                minPrice = prices[i];
            }
            maxProfit = Math.max(maxProfit, prices[i]-minPrice);
        }
        return  maxProfit;
    }

    public static void main(String[] args) {
        BuySellStock bs = new BuySellStock();
        System.out.println(bs.maxProfit(new int[]{7,1,5,3,6,4}));
    }
}
