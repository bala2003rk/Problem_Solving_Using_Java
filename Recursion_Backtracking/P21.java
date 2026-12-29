package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.math.BigInteger;
import java.util.Arrays;

/**
 * 21. Coin Change Recursion
 *
 * Counts unordered ways to make an amount with unlimited coins of each denomination.
 * Time: O(amount * numberOfCoins); memo space: O(amount * numberOfCoins).
 */
public class P21 {
  public static BigInteger countWays(int[] coins, int amount) {
    if (amount < 0) throw new IllegalArgumentException("amount must be non-negative");
    int[] sorted = coins.clone();
    Arrays.sort(sorted);
    for (int coin : sorted) {
      if (coin <= 0) throw new IllegalArgumentException("coin denominations must be positive");
    }
    int uniqueCount = 0;
    for (int coin : sorted) {
      if (uniqueCount == 0 || sorted[uniqueCount - 1] != coin) sorted[uniqueCount++] = coin;
    }
    int[] uniqueCoins = Arrays.copyOf(sorted, uniqueCount);
    BigInteger[][] memo = new BigInteger[uniqueCoins.length + 1][amount + 1];
    return count(uniqueCoins, 0, amount, memo);
  }

  private static BigInteger count(int[] coins, int index, int remaining, BigInteger[][] memo) {
    if (remaining == 0) return BigInteger.ONE;
    if (index == coins.length) return BigInteger.ZERO;
    if (memo[index][remaining] == null) {
      BigInteger ways = count(coins, index + 1, remaining, memo);
      if (coins[index] <= remaining) {
        ways = ways.add(count(coins, index, remaining - coins[index], memo));
      }
      memo[index][remaining] = ways;
    }
    return memo[index][remaining];
  }

  public static void main(String[] args) {
    System.out.println(countWays(new int[] {1, 2, 5}, 5));
  }
}
