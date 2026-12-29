package Problem_Solving_Using_Java.Dynamic_Programming;

/** 7. Longest common subsequence length using O(min(m,n)) extra space. */
public class P07 {
  public static int lcs(String first, String second) {
    if (first == null || second == null) throw new IllegalArgumentException("Strings must not be null");
    if (second.length() > first.length()) return lcs(second, first);
    int[] dp = new int[second.length() + 1];
    for (int i = 1; i <= first.length(); i++) {
      int diagonal = 0;
      for (int j = 1; j <= second.length(); j++) {
        int above = dp[j];
        dp[j] = first.charAt(i - 1) == second.charAt(j - 1)
            ? diagonal + 1 : Math.max(dp[j], dp[j - 1]);
        diagonal = above;
      }
    }
    return dp[second.length()];
  }

  public static void main(String[] args) {
    System.out.println("LCS length of \"abcde\" and \"ace\" = " + lcs("abcde", "ace"));
  }
}
