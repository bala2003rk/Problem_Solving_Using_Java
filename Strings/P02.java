package Problem_Solving_Using_Java.Strings;

/** Finds the longest palindromic substring by expanding around each center. */
public class P02 {
  public static String longestPalindrome(String text) {
    if (text == null || text.isEmpty()) return "";
    int start = 0, end = 0;
    for (int center = 0; center < text.length(); center++) {
      int length = Math.max(expand(text, center, center), expand(text, center, center + 1));
      if (length > end - start + 1) {
        start = center - (length - 1) / 2;
        end = center + length / 2;
      }
    }
    return text.substring(start, end + 1);
  }

  private static int expand(String text, int left, int right) {
    while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
      left--;
      right++;
    }
    return right - left - 1;
  }

  public static void main(String[] args) {
    System.out.println("Longest palindrome: " + longestPalindrome("babad"));
  }
}
