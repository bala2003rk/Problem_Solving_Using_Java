package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Merge sort. Time: O(n log n); extra space: O(n). */
public class P04 {
  public static void sort(int[] values) {
    if (values.length > 1) {
      mergeSort(values, new int[values.length], 0, values.length - 1);
    }
  }

  private static void mergeSort(int[] values, int[] buffer, int left, int right) {
    if (left >= right) {
      return;
    }
    int middle = left + (right - left) / 2;
    mergeSort(values, buffer, left, middle);
    mergeSort(values, buffer, middle + 1, right);
    int i = left;
    int j = middle + 1;
    int next = left;
    while (i <= middle && j <= right) {
      buffer[next++] = values[i] <= values[j] ? values[i++] : values[j++];
    }
    while (i <= middle) {
      buffer[next++] = values[i++];
    }
    while (j <= right) {
      buffer[next++] = values[j++];
    }
    System.arraycopy(buffer, left, values, left, right - left + 1);
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    sort(values);
    System.out.println("Merge sorted: " + Arrays.toString(values));
  }
}
