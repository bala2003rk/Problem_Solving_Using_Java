package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 1. Factorial
 *
 * Recursive definition: n! = n * (n - 1)!, with 0! = 1.
 * Time: O(n); stack space: O(n).
 */
public class P01 {
  public static long factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    if (n <= 1) return 1;
    return Math.multiplyExact(n, factorial(n - 1));
  }

  public static void main(String[] args) {
    System.out.println("5! = " + factorial(5));
  }
}
