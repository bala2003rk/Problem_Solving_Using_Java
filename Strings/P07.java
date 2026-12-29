package Problem_Solving_Using_Java.Strings;

import java.util.ArrayDeque;
import java.util.Deque;

/** Validates that brackets are properly nested and matched. */
public class P07 {
  public static boolean isValid(String text) {
    if (text == null) return false;
    Deque<Character> openings = new ArrayDeque<>();
    for (int i = 0; i < text.length(); i++) {
      char ch = text.charAt(i);
      if (ch == '(' || ch == '[' || ch == '{') openings.push(ch);
      else if (ch == ')' || ch == ']' || ch == '}') {
        if (openings.isEmpty() || !matches(openings.pop(), ch)) return false;
      } else return false;
    }
    return openings.isEmpty();
  }

  private static boolean matches(char open, char close) {
    return (open == '(' && close == ')') || (open == '[' && close == ']')
        || (open == '{' && close == '}');
  }

  public static void main(String[] args) {
    System.out.println("{[()]} is valid: " + isValid("{[()]}"));
  }
}
