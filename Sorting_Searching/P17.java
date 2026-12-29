package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;
import java.util.PriorityQueue;

/** Merges sorted arrays in O(N log k) time with a min-heap. */
public class P17 {
  private static final class Cursor {
    final int value;
    final int arrayIndex;
    final int elementIndex;

    Cursor(int value, int arrayIndex, int elementIndex) {
      this.value = value;
      this.arrayIndex = arrayIndex;
      this.elementIndex = elementIndex;
    }
  }

  public static int[] mergeKSortedArrays(int[][] arrays) {
    int total = 0;
    for (int[] array : arrays) {
      total = Math.addExact(total, array.length);
    }
    int[] result = new int[total];
    PriorityQueue<Cursor> queue = new PriorityQueue<>((a, b) -> {
      int byValue = Integer.compare(a.value, b.value);
      if (byValue != 0) {
        return byValue;
      }
      int byArray = Integer.compare(a.arrayIndex, b.arrayIndex);
      return byArray != 0 ? byArray : Integer.compare(a.elementIndex, b.elementIndex);
    });
    for (int i = 0; i < arrays.length; i++) {
      if (arrays[i].length > 0) {
        queue.offer(new Cursor(arrays[i][0], i, 0));
      }
    }
    for (int out = 0; out < result.length; out++) {
      Cursor cursor = queue.remove();
      result[out] = cursor.value;
      int next = cursor.elementIndex + 1;
      if (next < arrays[cursor.arrayIndex].length) {
        queue.offer(new Cursor(arrays[cursor.arrayIndex][next], cursor.arrayIndex, next));
      }
    }
    return result;
  }

  public static void main(String[] args) {
    int[][] arrays = {{1, 4, 7}, {2, 5}, {3, 6, 9}};
    System.out.println("Merged arrays: " + Arrays.toString(mergeKSortedArrays(arrays)));
  }
}
