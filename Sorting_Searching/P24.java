package Problem_Solving_Using_Java.Sorting_Searching;

/** Median of two sorted arrays in O(log(min(m, n))) time. */
public class P24 {
  public static double medianOfSortedArrays(int[] first, int[] second) {
    if (first.length > second.length) {
      return medianOfSortedArrays(second, first);
    }
    long totalLength = (long) first.length + second.length;
    if (totalLength == 0) {
      throw new IllegalArgumentException("At least one array must be non-empty");
    }
    int low = 0;
    int high = first.length;
    while (low <= high) {
      int cutFirst = low + (high - low) / 2;
      int cutSecond = (int) ((totalLength + 1) / 2 - cutFirst);
      int leftFirst = cutFirst == 0 ? Integer.MIN_VALUE : first[cutFirst - 1];
      int rightFirst = cutFirst == first.length ? Integer.MAX_VALUE : first[cutFirst];
      int leftSecond = cutSecond == 0 ? Integer.MIN_VALUE : second[cutSecond - 1];
      int rightSecond = cutSecond == second.length ? Integer.MAX_VALUE : second[cutSecond];
      if (leftFirst <= rightSecond && leftSecond <= rightFirst) {
        int leftMaximum = Math.max(leftFirst, leftSecond);
        if ((totalLength & 1) == 1) {
          return leftMaximum;
        }
        int rightMinimum = Math.min(rightFirst, rightSecond);
        return ((long) leftMaximum + rightMinimum) / 2.0;
      }
      if (leftFirst > rightSecond) {
        high = cutFirst - 1;
      } else {
        low = cutFirst + 1;
      }
    }
    throw new IllegalArgumentException("Input arrays must be sorted in ascending order");
  }

  public static void main(String[] args) {
    int[] first = {1, 3};
    int[] second = {2, 4};
    System.out.println("Median: " + medianOfSortedArrays(first, second));
  }
}
