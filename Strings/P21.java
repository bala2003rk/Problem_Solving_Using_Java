package Problem_Solving_Using_Java.Strings;

import java.util.ArrayDeque;
import java.util.Deque;

/** Decodes repetition expressions such as "3[a2[c]]" with nested brackets. */
public class P21 {
  public static String decodeString(String encoded) {
    if (encoded == null) throw new IllegalArgumentException("Encoded string cannot be null");
    Deque<Integer> counts = new ArrayDeque<>();
    Deque<StringBuilder> prefixes = new ArrayDeque<>();
    StringBuilder current = new StringBuilder();
    int count = 0;
    boolean readingCount = false;
    for (int i = 0; i < encoded.length(); i++) {
      char ch = encoded.charAt(i);
      if (Character.isDigit(ch)) {
        readingCount = true;
        count = Math.addExact(Math.multiplyExact(count, 10), ch - '0');
      } else if (ch == '[') {
        if (!readingCount) throw new IllegalArgumentException("Opening bracket requires a repeat count");
        counts.push(count);
        prefixes.push(current);
        current = new StringBuilder();
        count = 0;
        readingCount = false;
      } else if (ch == ']') {
        if (readingCount || counts.isEmpty()) throw new IllegalArgumentException("Unmatched closing bracket");
        int repetitions = counts.pop();
        StringBuilder expanded = prefixes.pop();
        for (int repeat = 0; repeat < repetitions; repeat++) expanded.append(current);
        current = expanded;
      } else {
        if (readingCount) throw new IllegalArgumentException("Repeat count must be followed by '['");
        current.append(ch);
      }
    }
    if (readingCount || !counts.isEmpty()) throw new IllegalArgumentException("Incomplete repetition expression");
    return current.toString();
  }

  public static void main(String[] args) {
    String sample = "3[a2[c]]";
    System.out.println(sample + " -> " + decodeString(sample));
  }
}
