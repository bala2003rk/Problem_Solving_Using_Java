package Problem_Solving_Using_Java.Arrays;

public class P25 {
  public static long maxProfit(int[] prices) {
    if (prices == null) {
      throw new IllegalArgumentException("Prices must not be null");
    }
    long profit = 0;
    for (int i = 1; i < prices.length; i++) {
      if (prices[i] > prices[i - 1]) {
        profit += (long) prices[i] - prices[i - 1];
      }
    }
    return profit;
  }

  public static void main(String[] args) {
    System.out.println("Maximum profit with multiple transactions: "
        + maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
  }
}
