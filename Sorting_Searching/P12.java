package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Searches a rotated ascending array (duplicates allowed); returns an index or -1. */
public class P12 {
  public static int search(int[] values, int target) {
    int low = 0;
    int high = values.length - 1;
    while (low <= high) {
      int middle = low + (high - low) / 2;
      if (values[middle] == target) {
        return middle;
      }
      if (values[low] == values[middle] && values[middle] == values[high]) {
        low++;
        high--;
      } else if (values[low] <= values[middle]) {
        if (values[low] <= target && target < values[middle]) {
          high = middle - 1;
        } else {
          low = middle + 1;
        }
      } else if (values[middle] < target && target <= values[high]) {
        low = middle + 1;
      } else {
        high = middle - 1;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int[] values = {6, 7, 8, 1, 2, 3, 4};
    System.out.println("Index of 2 in " + Arrays.toString(values) + ": " + search(values, 2));
  }
}
