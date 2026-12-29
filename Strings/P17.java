package Problem_Solving_Using_Java.Strings;

import java.util.ArrayList;
import java.util.List;

/** Finds pattern matches with a rolling hash and verifies hash matches. */
public class P17 {
  private static final long MODULUS = 1_000_000_007L;
  private static final long BASE = 256L;

  public static List<Integer> search(String text, String pattern) {
    List<Integer> matches = new ArrayList<>();
    if (text == null || pattern == null) return matches;
    if (pattern.isEmpty()) {
      matches.add(0);
      return matches;
    }
    if (pattern.length() > text.length()) return matches;
    int length = pattern.length();
    long highPower = 1, patternHash = 0, windowHash = 0;
    for (int i = 1; i < length; i++) highPower = highPower * BASE % MODULUS;
    for (int i = 0; i < length; i++) {
      patternHash = (patternHash * BASE + pattern.charAt(i)) % MODULUS;
      windowHash = (windowHash * BASE + text.charAt(i)) % MODULUS;
    }
    for (int start = 0; start <= text.length() - length; start++) {
      if (patternHash == windowHash && text.regionMatches(start, pattern, 0, length)) matches.add(start);
      if (start < text.length() - length) {
        long remainder = (windowHash - text.charAt(start) * highPower % MODULUS + MODULUS) % MODULUS;
        windowHash = (remainder * BASE + text.charAt(start + length)) % MODULUS;
      }
    }
    return matches;
  }

  public static void main(String[] args) {
    System.out.println("Matches: " + search("abracadabra", "abra"));
  }
}
