package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Finds the 1-based kth largest value using three-way quickselect. */
public class P15 {
  public static int kthLargest(int[] values, int k) {
    if (k < 1 || k > values.length) {
      throw new IllegalArgumentException("k must be between 1 and the number of values");
    }
    int[] copy = values.clone();
    int target = copy.length - k;
    int low = 0;
    int high = copy.length - 1;
    while (low <= high) {
      int pivot = copy[low + (high - low) / 2];
      int less = low;
      int current = low;
      int greater = high;
      while (current <= greater) {
        if (copy[current] < pivot) {
          swap(copy, less++, current++);
        } else if (copy[current] > pivot) {
          swap(copy, current, greater--);
        } else {
          current++;
        }
      }
      if (target < less) {
        high = less - 1;
      } else if (target > greater) {
        low = greater + 1;
      } else {
        return copy[target];
      }
    }
    throw new IllegalStateException("Quickselect did not find the requested value");
  }

  private static void swap(int[] values, int i, int j) {
    int temp = values[i];
    values[i] = values[j];
    values[j] = temp;
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    System.out.println("Values: " + Arrays.toString(values));
    System.out.println("2nd largest: " + kthLargest(values, 2));
  }
}
