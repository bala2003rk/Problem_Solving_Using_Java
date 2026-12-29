package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Heap sort. Time: O(n log n); space: O(1). */
public class P06 {
  public static void sort(int[] values) {
    int size = values.length;
    for (int root = size / 2 - 1; root >= 0; root--) {
      siftDown(values, root, size);
    }
    for (int end = size - 1; end > 0; end--) {
      int temp = values[0];
      values[0] = values[end];
      values[end] = temp;
      siftDown(values, 0, end);
    }
  }

  private static void siftDown(int[] values, int root, int size) {
    while (root * 2 + 1 < size) {
      int child = root * 2 + 1;
      if (child + 1 < size && values[child] < values[child + 1]) {
        child++;
      }
      if (values[root] >= values[child]) {
        return;
      }
      int temp = values[root];
      values[root] = values[child];
      values[child] = temp;
      root = child;
    }
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    sort(values);
    System.out.println("Heap sorted: " + Arrays.toString(values));
  }
}
