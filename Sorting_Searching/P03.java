package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Insertion sort. Time: O(n^2) worst case; space: O(1). */
public class P03 {
  public static void sort(int[] values) {
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      int position = i - 1;
      while (position >= 0 && values[position] > value) {
        values[position + 1] = values[position];
        position--;
      }
      values[position + 1] = value;
    }
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    sort(values);
    System.out.println("Insertion sorted: " + Arrays.toString(values));
  }
}
