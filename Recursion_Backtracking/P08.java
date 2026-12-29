package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 8. Combination Sum II
 *
 * Finds unique combinations summing to target; each array element can be used once.
 * The search is exponential in the number of candidates.
 */
public class P08 {
  public static List<List<Integer>> combinationSumOnce(int[] candidates, int target) {
    if (target < 0) throw new IllegalArgumentException("target must be non-negative");
    int[] sorted = candidates.clone();
    Arrays.sort(sorted);
    for (int value : sorted) {
      if (value <= 0) throw new IllegalArgumentException("candidates must be positive");
    }
    List<List<Integer>> result = new ArrayList<>();
    findCombinations(sorted, target, 0, new ArrayList<Integer>(), result);
    return result;
  }

  private static void findCombinations(
      int[] candidates, int remaining, int start, List<Integer> current,
      List<List<Integer>> result) {
    if (remaining == 0) {
      result.add(new ArrayList<>(current));
      return;
    }
    for (int i = start; i < candidates.length && candidates[i] <= remaining; i++) {
      if (i > start && candidates[i] == candidates[i - 1]) continue;
      current.add(candidates[i]);
      findCombinations(candidates, remaining - candidates[i], i + 1, current, result);
      current.remove(current.size() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println(combinationSumOnce(new int[] {10, 1, 2, 7, 6, 1, 5}, 8));
  }
}
