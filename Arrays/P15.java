package Problem_Solving_Using_Java.Arrays;

import java.util.HashSet;
import java.util.Set;

public class P15 {
  public static int longestConsecutive(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    Set<Integer> numbers = new HashSet<>();
    for (int value : values) {
      numbers.add(value);
    }
    int longest = 0;
    for (int value : numbers) {
      if (value == Integer.MIN_VALUE || !numbers.contains(value - 1)) {
        int length = 1;
        int current = value;
        while (current != Integer.MAX_VALUE && numbers.contains(current + 1)) {
          current++;
          length++;
        }
        longest = Math.max(longest, length);
      }
    }
    return longest;
  }

  public static void main(String[] args) {
    System.out.println("Longest consecutive length: "
        + longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}));
  }
}
