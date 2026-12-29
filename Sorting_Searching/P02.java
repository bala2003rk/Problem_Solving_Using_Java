package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Selection sort. Time: O(n^2); space: O(1). */
public class P02 {
  public static void sort(int[] values) {
    for (int i = 0; i < values.length - 1; i++) {
      int minimum = i;
      for (int j = i + 1; j < values.length; j++) {
        if (values[j] < values[minimum]) {
          minimum = j;
        }
      }
      int temp = values[i];
      values[i] = values[minimum];
      values[minimum] = temp;
    }
  }

  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    sort(values);
    System.out.println("Selection sorted: " + Arrays.toString(values));
  }
}
