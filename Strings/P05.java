package Problem_Solving_Using_Java.Strings;

import java.util.HashMap;
import java.util.Map;

/** Returns the length of the longest substring without repeated characters. */
public class P05 {
  public static int lengthOfLongestSubstring(String text) {
    if (text == null) return 0;
    Map<Character, Integer> lastSeen = new HashMap<>();
    int start = 0, longest = 0;
    for (int i = 0; i < text.length(); i++) {
      Integer previous = lastSeen.put(text.charAt(i), i);
      if (previous != null && previous >= start) start = previous + 1;
      longest = Math.max(longest, i - start + 1);
    }
    return longest;
  }

  public static void main(String[] args) {
    System.out.println("Longest unique-substring length: " + lengthOfLongestSubstring("abcabcbb"));
  }
}
