package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 6. Permutations
 *
 * Generates distinct permutations, including when input values repeat.
 * Time: O(n * n!); output space: O(n * n!).
 */
public class P06 {
  public static List<List<Integer>> permutations(int[] values) {
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    List<List<Integer>> result = new ArrayList<>();
    generatePermutations(sorted, new boolean[sorted.length], new ArrayList<Integer>(), result);
    return result;
  }

  private static void generatePermutations(
      int[] values, boolean[] used, List<Integer> current, List<List<Integer>> result) {
    if (current.size() == values.length) {
      result.add(new ArrayList<>(current));
      return;
    }
    for (int i = 0; i < values.length; i++) {
      if (used[i] || (i > 0 && values[i] == values[i - 1] && !used[i - 1])) continue;
      used[i] = true;
      current.add(values[i]);
      generatePermutations(values, used, current, result);
      current.remove(current.size() - 1);
      used[i] = false;
    }
  }

  public static void main(String[] args) {
    System.out.println(permutations(new int[] {1, 1, 2}));
  }
}
