package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 25. Expression Add Operators
 *
 * Inserts +, -, or * between digits to produce expressions equal to target.
 * Time is exponential in the number of digits; output size can also be exponential.
 */
public class P25 {
  public static List<String> addOperators(String digits, long target) {
    List<String> result = new ArrayList<>();
    if (digits == null || digits.isEmpty()) return result;
    buildExpressions(digits, target, 0, 0, 0, new StringBuilder(), result);
    return result;
  }

  private static void buildExpressions(
      String digits, long target, int index, long value, long lastTerm,
      StringBuilder expression, List<String> result) {
    if (index == digits.length()) {
      if (value == target) result.add(expression.toString());
      return;
    }
    for (int end = index; end < digits.length(); end++) {
      if (end > index && digits.charAt(index) == '0') break;
      long number;
      try {
        number = Long.parseLong(digits.substring(index, end + 1));
      } catch (NumberFormatException overflow) {
        break;
      }
      int previousLength = expression.length();
      if (index == 0) {
        expression.append(number);
        buildExpressions(digits, target, end + 1, number, number, expression, result);
        expression.setLength(previousLength);
        continue;
      }
      try {
        expression.append('+').append(number);
        buildExpressions(digits, target, end + 1, Math.addExact(value, number), number,
            expression, result);
      } catch (ArithmeticException overflow) {
        // Ignore branches whose intermediate values do not fit in a long.
      }
      expression.setLength(previousLength);
      try {
        expression.append('-').append(number);
        buildExpressions(digits, target, end + 1, Math.subtractExact(value, number), -number,
            expression, result);
      } catch (ArithmeticException overflow) {
        // Ignore branches whose intermediate values do not fit in a long.
      }
      expression.setLength(previousLength);
      try {
        long product = Math.multiplyExact(lastTerm, number);
        long multipliedValue = Math.addExact(Math.subtractExact(value, lastTerm), product);
        expression.append('*').append(number);
        buildExpressions(digits, target, end + 1, multipliedValue, product, expression, result);
      } catch (ArithmeticException overflow) {
        // Ignore branches whose intermediate values do not fit in a long.
      }
      expression.setLength(previousLength);
    }
  }

  public static void main(String[] args) {
    System.out.println(addOperators("123", 6));
  }
}
