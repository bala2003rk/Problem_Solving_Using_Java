package Problem_Solving_Using_Java.Dynamic_Programming;

/**
 * 8. Longest Increasing Subsequence
 *
 * Approach: identify input/output, choose the appropriate technique, and trace edge cases.
 * Complexity: depends on the chosen solution; analyze time and extra space explicitly.
 */
public class P08 {
  public static void main(String[] args) {
    int[] dp = new int[6];
    dp[0] = 1;
    dp[1] = 1;
    for (int i = 2; i < dp.length; i++) dp[i] = dp[i - 1] + dp[i - 2];
    System.out.println("DP Fibonacci: " + dp[5]);
  }
}
