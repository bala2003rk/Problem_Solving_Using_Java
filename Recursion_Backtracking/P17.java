package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.math.BigInteger;

/**
 * 17. Climbing Stairs
 *
 * Counts ways to reach step n by taking one or two steps at a time.
 * Time and memo space: O(n).
 */
public class P17 {
  public static BigInteger climbingStairs(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    return ways(n, new BigInteger[n + 1]);
  }

  private static BigInteger ways(int n, BigInteger[] memo) {
    if (n <= 1) return BigInteger.ONE;
    if (memo[n] == null) memo[n] = ways(n - 1, memo).add(ways(n - 2, memo));
    return memo[n];
  }

  public static void main(String[] args) {
    System.out.println("Ways to climb 5 steps: " + climbingStairs(5));
  }
}
