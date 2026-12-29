package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.math.BigInteger;

/**
 * 20. Target Sum
 *
 * Counts assignments of plus/minus signs that make the input sum to target.
 * Time: O(2^n); recursion space: O(n).
 */
public class P20 {
  public static BigInteger countTargetSumWays(int[] values, int target) {
    return count(values, 0, target);
  }

  private static BigInteger count(int[] values, int index, long remaining) {
    if (index == values.length) return remaining == 0 ? BigInteger.ONE : BigInteger.ZERO;
    return count(values, index + 1, remaining - values[index])
        .add(count(values, index + 1, remaining + values[index]));
  }

  public static void main(String[] args) {
    System.out.println(countTargetSumWays(new int[] {1, 1, 1, 1, 1}, 3));
  }
}
