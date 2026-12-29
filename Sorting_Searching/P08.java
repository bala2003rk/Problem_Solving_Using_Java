package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Byte-wise LSD radix sort for all signed 32-bit integers. Time: O(4n). */
public class P08 {
  public static void sort(int[] values) {
    int[] output = new int[values.length];
    for (int shift = 0; shift < 32; shift += 8) {
      int[] counts = new int[256];
      for (int value : values) {
        int key = value ^ Integer.MIN_VALUE;
        counts[(key >>> shift) & 0xff]++;
      }
      for (int i = 1; i < counts.length; i++) {
        counts[i] += counts[i - 1];
      }
      for (int i = values.length - 1; i >= 0; i--) {
        int value = values[i];
        int key = value ^ Integer.MIN_VALUE;
        output[--counts[(key >>> shift) & 0xff]] = value;
      }
      System.arraycopy(output, 0, values, 0, values.length);
    }
  }

  public static void main(String[] args) {
    int[] values = {5, -20, Integer.MAX_VALUE, 1, Integer.MIN_VALUE};
    sort(values);
    System.out.println("Radix sorted: " + Arrays.toString(values));
  }
}
