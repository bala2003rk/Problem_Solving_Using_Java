package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.Arrays;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/** 23. Word break using a dictionary and prefix-reachability DP. */
public class P23 {
  private static final class TrieNode {
    final Map<Character, TrieNode> children = new HashMap<>();
    boolean terminal;
  }

  public static boolean wordBreak(String text, Set<String> dictionary) {
    if (text == null || dictionary == null) throw new IllegalArgumentException("Inputs must not be null");
    TrieNode root = new TrieNode();
    for (String word : dictionary) {
      if (word == null) throw new IllegalArgumentException("Dictionary words must not be null");
        if (word.isEmpty()) continue;
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++)
          node = node.children.computeIfAbsent(word.charAt(i), ignored -> new TrieNode());
        node.terminal = true;
    }
    boolean[] reachable = new boolean[text.length() + 1];
    reachable[0] = true;
    for (int start = 0; start < text.length(); start++) {
        if (!reachable[start]) continue;
        TrieNode node = root;
        for (int end = start; end < text.length(); end++) {
          node = node.children.get(text.charAt(end));
          if (node == null) break;
          if (node.terminal) reachable[end + 1] = true;
        }
    }
    return reachable[text.length()];
  }

  public static void main(String[] args) {
    System.out.println("Can \"leetcode\" be segmented? "
        + wordBreak("leetcode", new HashSet<>(Arrays.asList("leet", "code"))));
  }
}
