package Problem_Solving_Using_Java.Dynamic_Programming;

/** 22. Determine whether a string is an interleaving of two other strings. */
public class P22 {
  public static boolean isInterleave(String first, String second, String combined) {
    if (first == null || second == null || combined == null)
      throw new IllegalArgumentException("Strings must not be null");
    if (first.length() + second.length() != combined.length()) return false;
    if (second.length() > first.length()) return isInterleave(second, first, combined);
    boolean[] dp = new boolean[second.length() + 1];
    dp[0] = true;
    for (int j = 1; j <= second.length(); j++)
      dp[j] = dp[j - 1] && second.charAt(j - 1) == combined.charAt(j - 1);
    for (int i = 1; i <= first.length(); i++) {
      dp[0] = dp[0] && first.charAt(i - 1) == combined.charAt(i - 1);
      for (int j = 1; j <= second.length(); j++) {
        char next = combined.charAt(i + j - 1);
        dp[j] = (dp[j] && first.charAt(i - 1) == next)
            || (dp[j - 1] && second.charAt(j - 1) == next);
      }
    }
    return dp[second.length()];
  }

  public static void main(String[] args) {
    System.out.println("Is \"aaxaby\" an interleaving of \"aab\" and \"axy\"? "
        + isInterleave("aab", "axy", "aaxaby"));
  }
}
