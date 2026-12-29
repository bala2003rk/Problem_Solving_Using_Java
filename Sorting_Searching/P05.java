package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** In-place quicksort using three-way partitioning; average O(n log n). */
public class P05 {
  public static void sort(int[] values) {
    quickSort(values, 0, values.length - 1);
  }

  private static void quickSort(int[] values, int low, int high) {
    while (low < high) {
      int pivot = values[low + (high - low) / 2];
      int less = low;
      int current = low;
      int greater = high;
      while (current <= greater) {
        if (values[current] < pivot) {
          swap(values, less++, current++);
        } else if (values[current] > pivot) {
          swap(values, current, greater--);
        } else {
          current++;
        }
      }
      if (less - low < high - greater) {
        quickSort(values, low, less - 1);
        low = greater + 1;
      } else {
        quickSort(values, greater + 1, high);
        high = less - 1;
      }
    }
  }

  private static void swap(int[] values, int i, int j) {
    int temp = values[i];
    values[i] = values[j];
    values[j] = temp;
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5, 2};
    sort(values);
    System.out.println("Quick sorted: " + Arrays.toString(values));
  }
}
