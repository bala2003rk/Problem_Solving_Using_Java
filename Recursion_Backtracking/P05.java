package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 5. Subsequences
 *
 * Builds every subsequence of a string while preserving character order.
 * Time and output space: O(n * 2^n).
 */
public class P05 {
  public static List<String> subsequences(String text) {
    List<String> result = new ArrayList<>();
    buildSubsequences(text, 0, new StringBuilder(), result);
    return result;
  }

  private static void buildSubsequences(
      String text, int index, StringBuilder current, List<String> result) {
    if (index == text.length()) {
      result.add(current.toString());
      return;
    }
    buildSubsequences(text, index + 1, current, result);
    current.append(text.charAt(index));
    buildSubsequences(text, index + 1, current, result);
    current.deleteCharAt(current.length() - 1);
  }

  public static void main(String[] args) {
    System.out.println(subsequences("abc"));
  }
}
