package Problem_Solving_Using_Java.Dynamic_Programming;

/** 17. Maximum stock profit with a one-day cooldown after selling. */
public class P17 {
  public static int maxProfit(int[] prices) {
    if (prices == null) throw new IllegalArgumentException("Prices must not be null");
    int holding = Integer.MIN_VALUE;
    int soldToday = Integer.MIN_VALUE;
    int resting = 0;
    for (int price : prices) {
      if (price < 0) throw new IllegalArgumentException("Prices must be non-negative");
      int previousHolding = holding;
      int previousSold = soldToday;
      holding = Math.max(holding, resting - price);
      soldToday = previousHolding == Integer.MIN_VALUE ? Integer.MIN_VALUE : previousHolding + price;
      resting = Math.max(resting, previousSold);
    }
    return Math.max(resting, soldToday);
  }

  public static void main(String[] args) {
    System.out.println("Maximum profit with cooldown = " + maxProfit(new int[] {1, 2, 3, 0, 2}));
  }
}
