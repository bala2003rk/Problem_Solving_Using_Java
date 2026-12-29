package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Finds a peak index (value >= neighbors) in O(log n); returns -1 if empty. */
public class P14 {
  public static int findPeak(int[] values) {
    if (values.length == 0) {
      return -1;
    }
    int low = 0;
    int high = values.length - 1;
    while (low < high) {
      int middle = low + (high - low) / 2;
      if (values[middle] < values[middle + 1]) {
        low = middle + 1;
      } else {
        high = middle;
      }
    }
    return low;
  }

  public static void main(String[] args) {
    int[] values = {1, 3, 7, 6, 4};
    int peak = findPeak(values);
    System.out.println("Peak in " + Arrays.toString(values) + ": index " + peak
        + ", value " + values[peak]);
  }
}
