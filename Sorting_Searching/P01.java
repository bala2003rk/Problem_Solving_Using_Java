package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Bubble sort. Time: O(n^2) worst case, O(n) best case; space: O(1). */
public class P01 {
  public static void sort(int[] values) {
    for (int end = values.length - 1; end > 0; end--) {
      boolean swapped = false;
      for (int i = 0; i < end; i++) {
        if (values[i] > values[i + 1]) {
          int temp = values[i];
          values[i] = values[i + 1];
          values[i + 1] = temp;
          swapped = true;
        }
      }
      if (!swapped) {
        break;
      }
    }
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    sort(values);
    System.out.println("Bubble sorted: " + Arrays.toString(values));
  }
}
