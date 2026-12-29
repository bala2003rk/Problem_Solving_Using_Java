package Problem_Solving_Using_Java.Dynamic_Programming;

/** 11. Longest palindromic subsequence length in O(n^2) time and O(n) space. */
public class P11 {
  public static int longestPalindromicSubsequence(String text) {
    if (text == null) throw new IllegalArgumentException("Text must not be null");
    int[] dp = new int[text.length()];
    for (int left = text.length() - 1; left >= 0; left--) {
      dp[left] = 1;
      int diagonal = 0;
      for (int right = left + 1; right < text.length(); right++) {
        int old = dp[right];
        dp[right] = text.charAt(left) == text.charAt(right)
            ? diagonal + 2 : Math.max(dp[right], dp[right - 1]);
        diagonal = old;
      }
    }
    return text.isEmpty() ? 0 : dp[text.length() - 1];
  }

  public static void main(String[] args) {
    System.out.println("Longest palindromic subsequence of \"bbbab\" = "
        + longestPalindromicSubsequence("bbbab"));
  }
}
