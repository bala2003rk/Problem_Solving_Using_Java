package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 15. Letter Combinations
 *
 * Maps each digit in 2-9 to its telephone keypad letters and forms all combinations.
 * Time and output space: O(4^n) in the worst case.
 */
public class P15 {
  private static final String[] KEYPAD = {
    "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
  };

  public static List<String> letterCombinations(String digits) {
    List<String> result = new ArrayList<>();
    if (digits == null || digits.isEmpty()) return result;
    for (int i = 0; i < digits.length(); i++) {
      if (digits.charAt(i) < '2' || digits.charAt(i) > '9') {
        throw new IllegalArgumentException("digits must be in the range 2-9");
      }
    }
    buildCombinations(digits, 0, new StringBuilder(), result);
    return result;
  }

  private static void buildCombinations(
      String digits, int index, StringBuilder current, List<String> result) {
    if (index == digits.length()) {
      result.add(current.toString());
      return;
    }
    String letters = KEYPAD[digits.charAt(index) - '0'];
    for (int i = 0; i < letters.length(); i++) {
      current.append(letters.charAt(i));
      buildCombinations(digits, index + 1, current, result);
      current.deleteCharAt(current.length() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println(letterCombinations("23"));
  }
}
