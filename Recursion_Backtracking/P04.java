package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 4. Print Subsets
 *
 * Generates every subset of the input array.
 * Time and output space: O(n * 2^n).
 */
public class P04 {
  public static List<List<Integer>> subsets(int[] values) {
    List<List<Integer>> result = new ArrayList<>();
    buildSubsets(values, 0, new ArrayList<Integer>(), result);
    return result;
  }

  private static void buildSubsets(
      int[] values, int index, List<Integer> current, List<List<Integer>> result) {
    if (index == values.length) {
      result.add(new ArrayList<>(current));
      return;
    }
    buildSubsets(values, index + 1, current, result);
    current.add(values[index]);
    buildSubsets(values, index + 1, current, result);
    current.remove(current.size() - 1);
  }

  public static void main(String[] args) {
    System.out.println(subsets(new int[] {1, 2, 3}));
  }
}
