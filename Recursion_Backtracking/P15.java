package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 15. Letter Combinations
 *
 * Approach: identify input/output, choose the appropriate technique, and trace edge cases.
 * Complexity: depends on the chosen solution; analyze time and extra space explicitly.
 */
public class P15 {
  static int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
  }

  public static void main(String[] args) {
    System.out.println("Factorial(5) = " + factorial(5));
  }
}
