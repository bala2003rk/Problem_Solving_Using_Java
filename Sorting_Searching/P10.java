package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Lower bound: index of the first element >= target, or array length. */
public class P10 {
  public static int lowerBound(int[] sortedValues, int target) {
    int low = 0;
    int high = sortedValues.length;
    while (low < high) {
      int middle = low + (high - low) / 2;
      if (sortedValues[middle] < target) {
        low = middle + 1;
      } else {
        high = middle;
      }
    }
    return low;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 5, 5, 9};
    System.out.println("Lower bound of 5 in " + Arrays.toString(values) + ": "
        + lowerBound(values, 5));
  }
}
