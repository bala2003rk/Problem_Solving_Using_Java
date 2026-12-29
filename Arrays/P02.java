package Problem_Solving_Using_Java.Arrays;

public class P02 {
  public static long maxProfit(int[] prices) {
    if (prices == null) {
      throw new IllegalArgumentException("Prices must not be null");
    }
    if (prices.length < 2) {
      return 0;
    }
    int lowestPrice = prices[0];
    long bestProfit = 0;
    for (int i = 1; i < prices.length; i++) {
      bestProfit = Math.max(bestProfit, (long) prices[i] - lowestPrice);
      lowestPrice = Math.min(lowestPrice, prices[i]);
    }
    return bestProfit;
  }

  public static void main(String[] args) {
    System.out.println("Maximum profit: " + maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
  }
}
