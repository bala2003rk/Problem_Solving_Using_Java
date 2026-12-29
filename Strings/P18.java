package Problem_Solving_Using_Java.Strings;

import java.util.ArrayList;
import java.util.List;

/** Finds all pattern occurrences in linear time with Knuth-Morris-Pratt. */
public class P18 {
  public static List<Integer> search(String text, String pattern) {
    List<Integer> matches = new ArrayList<>();
    if (text == null || pattern == null) return matches;
    if (pattern.isEmpty()) {
      matches.add(0);
      return matches;
    }
    int[] prefix = P12.prefixLengths(pattern);
    for (int i = 0, matched = 0; i < text.length();) {
      if (text.charAt(i) == pattern.charAt(matched)) {
        i++;
        if (++matched == pattern.length()) {
          matches.add(i - matched);
          matched = prefix[matched - 1];
        }
      } else if (matched > 0) matched = prefix[matched - 1];
      else i++;
    }
    return matches;
  }

  public static void main(String[] args) {
    System.out.println("Overlapping matches: " + search("aaaaa", "aa"));
  }
}
