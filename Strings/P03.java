package Problem_Solving_Using_Java.Strings;

import java.util.HashMap;
import java.util.Map;

/** Compares alphanumeric frequencies, ignoring case and punctuation. */
public class P03 {
  public static boolean areAnagrams(String first, String second) {
    if (first == null || second == null) return first == second;
    Map<Character, Integer> counts = new HashMap<>();
    for (int i = 0; i < first.length(); i++) {
      char ch = Character.toLowerCase(first.charAt(i));
      if (Character.isLetterOrDigit(ch)) counts.put(ch, counts.getOrDefault(ch, 0) + 1);
    }
    for (int i = 0; i < second.length(); i++) {
      char ch = Character.toLowerCase(second.charAt(i));
      if (Character.isLetterOrDigit(ch)) {
        Integer count = counts.get(ch);
        if (count == null) return false;
        if (count == 1) counts.remove(ch);
        else counts.put(ch, count - 1);
      }
    }
    return counts.isEmpty();
  }

  public static void main(String[] args) {
    System.out.println("listen / silent: " + areAnagrams("listen", "silent"));
  }
}
