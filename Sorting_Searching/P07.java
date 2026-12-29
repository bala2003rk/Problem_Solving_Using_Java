package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Stable counting sort supporting negative integers. Time/space: O(n + range). */
public class P07 {
  public static void sort(int[] values) {
    if (values.length < 2) {
      return;
    }
    int minimum = values[0];
    int maximum = values[0];
    for (int value : values) {
      minimum = Math.min(minimum, value);
      maximum = Math.max(maximum, value);
    }
    long range = (long) maximum - minimum + 1;
    if (range > Integer.MAX_VALUE - 8) {
      throw new IllegalArgumentException("Value range is too large for counting sort");
    }
    int[] counts = new int[(int) range];
    for (int value : values) {
      counts[value - minimum]++;
    }
    for (int i = 1; i < counts.length; i++) {
      counts[i] += counts[i - 1];
    }
    int[] sorted = new int[values.length];
    for (int i = values.length - 1; i >= 0; i--) {
      int value = values[i];
      sorted[--counts[value - minimum]] = value;
    }
    System.arraycopy(sorted, 0, values, 0, values.length);
  }

  public static void main(String[] args) {
    int[] values = {5, -2, 9, 1, -2};
    sort(values);
    System.out.println("Counting sorted: " + Arrays.toString(values));
  }
}
