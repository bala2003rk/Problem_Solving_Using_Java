package Problem_Solving_Using_Java.Strings;

/** Returns the first index of a pattern in text, or -1 when absent. */
public class P12 {
  public static int strStr(String text, String pattern) {
    if (text == null || pattern == null) return -1;
    if (pattern.isEmpty()) return 0;
    int[] prefix = prefixLengths(pattern);
    for (int i = 0, matched = 0; i < text.length();) {
      if (text.charAt(i) == pattern.charAt(matched)) {
        i++;
        if (++matched == pattern.length()) return i - matched;
      } else if (matched > 0) matched = prefix[matched - 1];
      else i++;
    }
    return -1;
  }

  static int[] prefixLengths(String pattern) {
    int[] prefix = new int[pattern.length()];
    for (int i = 1, length = 0; i < pattern.length();) {
      if (pattern.charAt(i) == pattern.charAt(length)) prefix[i++] = ++length;
      else if (length > 0) length = prefix[length - 1];
      else prefix[i++] = 0;
    }
    return prefix;
  }

  public static void main(String[] args) {
    System.out.println("Index of \"needle\": " + strStr("find the needle in a haystack", "needle"));
  }
}
