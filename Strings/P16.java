package Problem_Solving_Using_Java.Strings;

/** Finds the shortest substring of text containing all pattern characters. */
public class P16 {
  public static String minWindow(String text, String pattern) {
    if (text == null || pattern == null || pattern.isEmpty() || text.length() < pattern.length()) return "";
    int[] needed = new int[Character.MAX_VALUE + 1];
    for (int i = 0; i < pattern.length(); i++) needed[pattern.charAt(i)]++;
    int remaining = pattern.length(), bestStart = 0, bestLength = Integer.MAX_VALUE;
    for (int left = 0, right = 0; right < text.length(); right++) {
      char added = text.charAt(right);
      if (needed[added] > 0) remaining--;
      needed[added]--;
      while (remaining == 0) {
        int length = right - left + 1;
        if (length < bestLength) {
          bestStart = left;
          bestLength = length;
        }
        char removed = text.charAt(left++);
        needed[removed]++;
        if (needed[removed] > 0) remaining++;
      }
    }
    return bestLength == Integer.MAX_VALUE ? "" : text.substring(bestStart, bestStart + bestLength);
  }

  public static void main(String[] args) {
    System.out.println("Minimum window: " + minWindow("ADOBECODEBANC", "ABC"));
  }
}
