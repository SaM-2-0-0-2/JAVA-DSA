public class BestTimetoBuyAndSellStock {
    public static void main(String[] args) {
        int StockValuesPerDay[] = {7,10,1,3,6,9,2,9};
        System.out.println("Max Profit: " + FindMaximumProfit(StockValuesPerDay));
    }    

    public static int FindMaximumProfit(int[] Prices) {
        int MaxProfit = 0, tempmin = Prices[0];
        for (int i=0; i<Prices.length; i++) {
            tempmin = Math.min(tempmin, Prices[i]);
            MaxProfit = Math.max(MaxProfit, Prices[i]-tempmin);
        }
        return MaxProfit;
    }
}
