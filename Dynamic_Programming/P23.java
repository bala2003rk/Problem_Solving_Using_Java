package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** 23. Word break using a dictionary and prefix-reachability DP. */
public class P23 {
  public static boolean wordBreak(String text, Set<String> dictionary) {
    if (text == null || dictionary == null) throw new IllegalArgumentException("Inputs must not be null");
    int maxWordLength = 0;
    for (String word : dictionary) {
      if (word == null) throw new IllegalArgumentException("Dictionary words must not be null");
      maxWordLength = Math.max(maxWordLength, word.length());
    }
    boolean[] reachable = new boolean[text.length() + 1];
    reachable[0] = true;
    for (int end = 1; end <= text.length(); end++)
      for (int start = Math.max(0, end - maxWordLength); start < end; start++)
        if (reachable[start] && dictionary.contains(text.substring(start, end))) {
          reachable[end] = true;
          break;
        }
    return reachable[text.length()];
  }

  public static void main(String[] args) {
    System.out.println("Can \"leetcode\" be segmented? "
        + wordBreak("leetcode", new HashSet<>(Arrays.asList("leet", "code"))));
  }
}
