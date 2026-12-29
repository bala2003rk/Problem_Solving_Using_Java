package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Binary search in a sorted array. Returns any matching index, or -1. */
public class P09 {
  public static int search(int[] sortedValues, int target) {
    int low = 0;
    int high = sortedValues.length - 1;
    while (low <= high) {
      int middle = low + (high - low) / 2;
      if (sortedValues[middle] == target) {
        return middle;
      }
      if (sortedValues[middle] < target) {
        low = middle + 1;
      } else {
        high = middle - 1;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 5, 5, 9};
    System.out.println("Index of 5 in " + Arrays.toString(values) + ": " + search(values, 5));
  }
}
