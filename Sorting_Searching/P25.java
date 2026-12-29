package Problem_Solving_Using_Java.Sorting_Searching;

/** Counts inversions in O(n log n) time and sorts the supplied array. */
public class P25 {
  public static long countInversions(int[] values) {
    return mergeCount(values, new int[values.length], 0, values.length);
  }

  private static long mergeCount(int[] values, int[] buffer, int start, int end) {
    if (end - start < 2) {
      return 0;
    }
    int middle = start + (end - start) / 2;
    long inversions = mergeCount(values, buffer, start, middle)
        + mergeCount(values, buffer, middle, end);
    int left = start;
    int right = middle;
    int next = start;
    while (left < middle && right < end) {
      if (values[left] <= values[right]) {
        buffer[next++] = values[left++];
      } else {
        buffer[next++] = values[right++];
        inversions += middle - left;
      }
    }
    while (left < middle) {
      buffer[next++] = values[left++];
    }
    while (right < end) {
      buffer[next++] = values[right++];
    }
    System.arraycopy(buffer, start, values, start, end - start);
    return inversions;
  }

  public static void main(String[] args) {
    int[] values = {2, 4, 1, 3, 5};
    long inversions = countInversions(values);
    System.out.println("Inversions: " + inversions + "; sorted: "
        + java.util.Arrays.toString(values));
  }
}
