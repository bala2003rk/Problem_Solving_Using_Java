package Problem_Solving_Using_Java.Strings;

/** Removes equal adjacent pairs, including pairs formed by earlier removals. */
public class P22 {
  public static String removeDuplicates(String text) {
    if (text == null || text.isEmpty()) return text == null ? null : "";
    char[] stack = new char[text.length()];
    int size = 0;
    for (int i = 0; i < text.length(); i++) {
      char ch = text.charAt(i);
      if (size > 0 && stack[size - 1] == ch) size--;
      else stack[size++] = ch;
    }
    return new String(stack, 0, size);
  }

  public static void main(String[] args) {
    System.out.println("After pair removals: " + removeDuplicates("abbaca"));
  }
}
