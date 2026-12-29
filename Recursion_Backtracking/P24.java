package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 24. Subset Sum
 *
 * Determines whether any subset of the values sums to target; negative values are supported.
 * Time: O(2^n); recursion space: O(n).
 */
public class P24 {
  public static boolean subsetSum(int[] values, int target) {
    return search(values, 0, target);
  }

  private static boolean search(int[] values, int index, long remaining) {
    if (remaining == 0) return true;
    if (index == values.length) return false;
    return search(values, index + 1, remaining - values[index])
        || search(values, index + 1, remaining);
  }

  public static void main(String[] args) {
    System.out.println(subsetSum(new int[] {3, 34, 4, 12, 5, 2}, 9));
  }
}
