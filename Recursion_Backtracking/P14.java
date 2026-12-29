package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 14. Palindrome Partitioning
 *
 * Returns all partitions in which every substring is a palindrome.
 * Time: O(n * 2^n) including construction of the returned partitions.
 */
public class P14 {
  public static List<List<String>> palindromePartitions(String text) {
    List<List<String>> result = new ArrayList<>();
    partition(text, 0, new ArrayList<String>(), result);
    return result;
  }

  private static void partition(
      String text, int start, List<String> current, List<List<String>> result) {
    if (start == text.length()) {
      result.add(new ArrayList<>(current));
      return;
    }
    for (int end = start; end < text.length(); end++) {
      if (!isPalindrome(text, start, end)) continue;
      current.add(text.substring(start, end + 1));
      partition(text, end + 1, current, result);
      current.remove(current.size() - 1);
    }
  }

  private static boolean isPalindrome(String text, int left, int right) {
    while (left < right) {
      if (text.charAt(left++) != text.charAt(right--)) return false;
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println(palindromePartitions("aab"));
  }
}
