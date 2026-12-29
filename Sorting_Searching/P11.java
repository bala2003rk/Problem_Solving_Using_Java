package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Upper bound: index of the first element > target, or array length. */
public class P11 {
  public static int upperBound(int[] sortedValues, int target) {
    int low = 0;
    int high = sortedValues.length;
    while (low < high) {
      int middle = low + (high - low) / 2;
      if (sortedValues[middle] <= target) {
        low = middle + 1;
      } else {
        high = middle;
      }
    }
    return low;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 5, 5, 9};
    System.out.println("Upper bound of 5 in " + Arrays.toString(values) + ": "
        + upperBound(values, 5));
  }
}
