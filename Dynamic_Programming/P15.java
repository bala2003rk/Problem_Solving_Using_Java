package Problem_Solving_Using_Java.Dynamic_Programming;

/** 15. Wildcard matching where '?' matches one character and '*' matches any sequence. */
public class P15 {
  public static boolean wildcardMatch(String text, String pattern) {
    if (text == null || pattern == null) throw new IllegalArgumentException("Inputs must not be null");
    boolean[] dp = new boolean[text.length() + 1];
    dp[0] = true;
    for (int p = 0; p < pattern.length(); p++) {
      char token = pattern.charAt(p);
      if (token == '*') {
        for (int i = 1; i <= text.length(); i++) dp[i] |= dp[i - 1];
      } else {
        for (int i = text.length(); i >= 1; i--)
          dp[i] = dp[i - 1] && (token == '?' || token == text.charAt(i - 1));
        dp[0] = false;
      }
    }
    return dp[text.length()];
  }

  public static void main(String[] args) {
    System.out.println("Does \"adceb\" match \"*a*b\"? " + wildcardMatch("adceb", "*a*b"));
  }
}
