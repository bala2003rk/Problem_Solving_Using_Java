package Problem_Solving_Using_Java.Greedy;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** Builds optimal prefix-free Huffman codes from symbol frequencies. */
public class P03 {
  private static final class Node {
    final char symbol;
    final char minSymbol;
    final long frequency;
    final Node left;
    final Node right;

    Node(char symbol, long frequency, Node left, Node right) {
      this.symbol = symbol;
      this.frequency = frequency;
      this.left = left;
      this.right = right;
      this.minSymbol = left == null ? symbol : (char) Math.min(left.minSymbol, right.minSymbol);
    }
  }

  public static Map<Character,String> buildCodes(Map<Character,Integer> frequencies) {
    if (frequencies == null) throw new IllegalArgumentException("Frequencies cannot be null");
    PriorityQueue<Node> queue = new PriorityQueue<>((a, b) -> {
      int byFrequency = Long.compare(a.frequency, b.frequency);
      return byFrequency != 0 ? byFrequency : Character.compare(a.minSymbol, b.minSymbol);
    });
    for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
      if (entry.getKey() == null || entry.getValue() == null || entry.getValue() <= 0)
        throw new IllegalArgumentException("Frequencies must be positive");
      queue.add(new Node(entry.getKey(), entry.getValue(), null, null));
    }
    if (queue.isEmpty()) return new HashMap<>();
    while (queue.size() > 1) {
      Node left = queue.remove();
      Node right = queue.remove();
      queue.add(new Node('\0', Math.addExact(left.frequency, right.frequency), left, right));
    }
    Map<Character, String> codes = new HashMap<>();
    assign(queue.remove(), "", codes);
    return codes;
  }

  private static void assign(Node node, String prefix, Map<Character, String> output) {
    if (node.left == null) {
      output.put(node.symbol, prefix.isEmpty() ? "0" : prefix);
      return;
    }
    assign(node.left, prefix + "0", output);
    assign(node.right, prefix + "1", output);
  }

  public static void main(String[] args) {
    Map<Character, Integer> frequencies = new HashMap<>();
    frequencies.put('a', 5);
    frequencies.put('b', 9);
    frequencies.put('c', 12);
    frequencies.put('d', 13);
    frequencies.put('e', 16);
    frequencies.put('f', 45);
    System.out.println("Huffman codes: " + buildCodes(frequencies));
  }
}
