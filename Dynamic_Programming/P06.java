package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.Arrays;

/** 6. Minimum number of coins needed to make an amount; -1 if impossible. */
public class P06 {
  public static int minCoins(int[] coins, int amount) {
    if (coins == null || amount < 0) throw new IllegalArgumentException("Invalid coins or amount");
    int[] best = new int[amount + 1];
    Arrays.fill(best, amount + 1);
    best[0] = 0;
    for (int coin : coins) {
      if (coin <= 0) throw new IllegalArgumentException("Coin values must be positive");
      for (int value = coin; value <= amount; value++)
        best[value] = Math.min(best[value], best[value - coin] + 1);
    }
    return best[amount] > amount ? -1 : best[amount];
  }

  public static void main(String[] args) {
    System.out.println("Minimum coins for 11 with [1, 2, 5] = " + minCoins(new int[] {1, 2, 5}, 11));
  }
}
