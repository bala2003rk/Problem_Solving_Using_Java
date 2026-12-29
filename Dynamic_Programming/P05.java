package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.HashSet;
import java.util.Set;

/** 5. Count unordered combinations of coins that make an amount. */
public class P05 {
  public static long countWays(int[] coins, int amount) {
    if (coins == null || amount < 0) throw new IllegalArgumentException("Invalid coins or amount");
    long[] ways = new long[amount + 1];
    ways[0] = 1;
    Set<Integer> processed = new HashSet<>();
    for (int coin : coins) {
      if (coin <= 0) throw new IllegalArgumentException("Coin values must be positive");
      if (!processed.add(coin)) continue;
      for (int value = coin; value <= amount; value++) ways[value] += ways[value - coin];
    }
    return ways[amount];
  }

  public static void main(String[] args) {
    System.out.println("Ways to make 5 with [1, 2, 5] = " + countWays(new int[] {1, 2, 5}, 5));
  }
}
