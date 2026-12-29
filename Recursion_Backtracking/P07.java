package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 7. Combination Sum
 *
 * Finds unique combinations whose values sum to target; each candidate may be reused.
 * The search is exponential in the number of combinations.
 */
public class P07 {
  public static List<List<Integer>> combinationSum(int[] candidates, int target) {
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
      findCombinations(candidates, remaining - candidates[i], i, current, result);
      current.remove(current.size() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println(combinationSum(new int[] {2, 3, 6, 7}, 7));
  }
}
