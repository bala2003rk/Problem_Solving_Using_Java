package Problem_Solving_Using_Java.Dynamic_Programming;

/** 16. Regex matching with '.' and '*' (zero or more of the preceding token). */
public class P16 {
  public static boolean isMatch(String text, String pattern) {
    if (text == null || pattern == null) throw new IllegalArgumentException("Inputs must not be null");
    boolean[] dp = new boolean[text.length() + 1];
    dp[0] = true;
    for (int j = 0; j < pattern.length();) {
      char token = pattern.charAt(j++);
      if (token == '*') return false;
      boolean repeated = j < pattern.length() && pattern.charAt(j) == '*';
      if (repeated) j++;
      boolean[] next = new boolean[text.length() + 1];
      if (repeated) {
        next[0] = dp[0];
        for (int i = 1; i <= text.length(); i++)
          next[i] = dp[i] || ((token == '.' || token == text.charAt(i - 1)) && next[i - 1]);
      } else {
        for (int i = text.length(); i >= 1; i--)
          next[i] = dp[i - 1] && (token == '.' || token == text.charAt(i - 1));
      }
      dp = next;
    }
    return dp[text.length()];
  }

  public static void main(String[] args) {
    System.out.println("Does \"aab\" match \"c*a*b\"? " + isMatch("aab", "c*a*b"));
  }
}
