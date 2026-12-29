package Problem_Solving_Using_Java.Strings;

/** Run-length encodes a string, adding counts for repeated characters. */
public class P08 {
  public static String compress(String text) {
    if (text == null || text.isEmpty()) return text == null ? null : "";
    StringBuilder result = new StringBuilder();
    for (int start = 0; start < text.length();) {
      int end = start + 1;
      while (end < text.length() && text.charAt(end) == text.charAt(start)) end++;
      result.append(text.charAt(start));
      if (end - start > 1) result.append(end - start);
      start = end;
    }
    return result.toString();
  }

  public static void main(String[] args) {
    System.out.println("Compressed a3b2c4d: " + compress("aaabbccccd"));
  }
}
