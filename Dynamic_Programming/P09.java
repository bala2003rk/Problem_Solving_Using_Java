package Problem_Solving_Using_Java.Dynamic_Programming;

/** 9. Levenshtein edit distance using O(min(m,n)) extra space. */
public class P09 {
  public static int editDistance(String source, String target) {
    if (source == null || target == null) throw new IllegalArgumentException("Strings must not be null");
    if (target.length() > source.length()) return editDistance(target, source);
    int[] dp = new int[target.length() + 1];
    for (int j = 0; j <= target.length(); j++) dp[j] = j;
    for (int i = 1; i <= source.length(); i++) {
      int diagonal = dp[0];
      dp[0] = i;
      for (int j = 1; j <= target.length(); j++) {
        int above = dp[j];
        dp[j] = source.charAt(i - 1) == target.charAt(j - 1)
            ? diagonal : 1 + Math.min(diagonal, Math.min(dp[j], dp[j - 1]));
        diagonal = above;
      }
    }
    return dp[target.length()];
  }

  public static void main(String[] args) {
    System.out.println("Edit distance from \"horse\" to \"ros\" = " + editDistance("horse", "ros"));
  }
}
