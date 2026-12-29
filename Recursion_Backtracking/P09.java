package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 9. Generate Parentheses
 *
 * Generates balanced strings containing n pairs of parentheses.
 * Time and output space are proportional to the nth Catalan number times n.
 */
public class P09 {
  public static List<String> generateParentheses(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    List<String> result = new ArrayList<>();
    buildParentheses(n, 0, 0, new StringBuilder(), result);
    return result;
  }

  private static void buildParentheses(
      int pairs, int opened, int closed, StringBuilder current, List<String> result) {
    if (current.length() == pairs * 2) {
      result.add(current.toString());
      return;
    }
    if (opened < pairs) {
      current.append('(');
      buildParentheses(pairs, opened + 1, closed, current, result);
      current.deleteCharAt(current.length() - 1);
    }
    if (closed < opened) {
      current.append(')');
      buildParentheses(pairs, opened, closed + 1, current, result);
      current.deleteCharAt(current.length() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println(generateParentheses(3));
  }
}
