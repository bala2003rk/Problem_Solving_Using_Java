package Problem_Solving_Using_Java.Arrays;

public class P23 {
  public static int findPeakElement(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    if (values.length == 0) {
      return -1;
    }
    int left = 0;
    int right = values.length - 1;
    while (left < right) {
      int middle = left + (right - left) / 2;
      if (values[middle] < values[middle + 1]) {
        left = middle + 1;
      } else {
        right = middle;
      }
    }
    return left;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 1, 3, 5, 6, 4};
    int peakIndex = findPeakElement(values);
    System.out.println("Peak at index " + peakIndex + ": " + values[peakIndex]);
  }
}
