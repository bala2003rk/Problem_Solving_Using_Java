package Problem_Solving_Using_Java.Strings;

/** Reverses word order and normalizes whitespace between words. */
public class P09 {
  public static String reverseWords(String text) {
    if (text == null || text.trim().isEmpty()) return "";
    String[] words = text.trim().split("\\s+");
    StringBuilder result = new StringBuilder();
    for (int i = words.length - 1; i >= 0; i--) {
      if (result.length() > 0) result.append(' ');
      result.append(words[i]);
    }
    return result.toString();
  }

  public static void main(String[] args) {
    System.out.println("Reversed words: " + reverseWords("  Java strings are useful  "));
  }
}
