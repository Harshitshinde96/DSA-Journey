//Leetcode 121

public class Best_Time_To_Buy_And_Sell_Stocks_121 {

  public static int maxProfit(int prices[]) {
    int buyPrice = Integer.MAX_VALUE;
    int maxProfit = 0;
    int profit;

    for (int i = 0; i < prices.length; i++) {
      if (buyPrice < prices[i]) { // Profit
        profit = prices[i] - buyPrice; // today's profit
        maxProfit = Math.max(profit, maxProfit);
      } else {
        buyPrice = prices[i];
      }
    }
    return maxProfit;
  }

  public static void main(String[] args) {
    int profit[] = {7, 1, 5, 3, 6, 4}; // O(n)
    int maxProfit = maxProfit(profit);
    System.err.println("Maximum profit is: " + maxProfit);
  }
}
