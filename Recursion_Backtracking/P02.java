package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.math.BigInteger;

/**
 * 2. Fibonacci
 *
 * Computes F(n) with recursive memoization.
 * Time: O(n); extra space: O(n), including the recursion stack.
 */
public class P02 {
  public static BigInteger fibonacci(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    return fibonacci(n, new BigInteger[n + 1]);
  }

  private static BigInteger fibonacci(int n, BigInteger[] memo) {
    if (n <= 1) return BigInteger.valueOf(n);
    if (memo[n] == null) {
      memo[n] = fibonacci(n - 1, memo).add(fibonacci(n - 2, memo));
    }
    return memo[n];
  }

  public static void main(String[] args) {
    System.out.println("F(10) = " + fibonacci(10));
  }
}
