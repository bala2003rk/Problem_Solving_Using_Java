package Problem_Solving_Using_Java.Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Groups strings by their sorted-character keys. */
public class P04 {
  public static List<List<String>> groupAnagrams(String[] words) {
    Map<String, List<String>> groups = new HashMap<>();
    if (words == null) return new ArrayList<>();
    for (String word : words) {
      char[] letters = word.toCharArray();
      Arrays.sort(letters);
      groups.computeIfAbsent(new String(letters), ignored -> new ArrayList<>()).add(word);
    }
    return new ArrayList<>(groups.values());
  }

  public static void main(String[] args) {
    System.out.println(groupAnagrams(new String[] {"eat", "tea", "bat"}));
  }
}
