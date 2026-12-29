package Problem_Solving_Using_Java.Strings;

import java.util.HashMap;
import java.util.Map;

/** Checks for a bijection between pattern characters and whitespace-delimited words. */
public class P24 {
  public static boolean wordPattern(String pattern, String sentence) {
    if (pattern == null || sentence == null) return false;
    String trimmed = sentence.trim();
    String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");
    if (pattern.length() != words.length) return false;
    Map<Character, String> forward = new HashMap<>();
    Map<String, Character> reverse = new HashMap<>();
    for (int i = 0; i < pattern.length(); i++) {
      char symbol = pattern.charAt(i);
      String word = words[i];
      if (forward.containsKey(symbol) && !forward.get(symbol).equals(word)) return false;
      if (reverse.containsKey(word) && reverse.get(word) != symbol) return false;
      forward.put(symbol, word);
      reverse.put(word, symbol);
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println("abba / dog cat cat dog: " + wordPattern("abba", "dog cat cat dog"));
  }
}
