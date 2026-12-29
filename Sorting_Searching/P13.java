package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Returns the first and last index of target in sorted values, or {-1, -1}. */
public class P13 {
  public static int[] searchRange(int[] sortedValues, int target) {
    int first = bound(sortedValues, target, false);
    if (first == sortedValues.length || sortedValues[first] != target) {
      return new int[] {-1, -1};
    }
    return new int[] {first, bound(sortedValues, target, true) - 1};
  }

  private static int bound(int[] values, int target, boolean afterEquals) {
    int low = 0;
    int high = values.length;
    while (low < high) {
      int middle = low + (high - low) / 2;
      if (values[middle] < target || (afterEquals && values[middle] == target)) {
        low = middle + 1;
      } else {
        high = middle;
      }
    }
    return low;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 5, 5, 5, 9};
    System.out.println("Range of 5 in " + Arrays.toString(values) + ": "
        + Arrays.toString(searchRange(values, 5)));
  }
}
