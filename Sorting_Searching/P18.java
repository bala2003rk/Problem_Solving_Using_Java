package Problem_Solving_Using_Java.Sorting_Searching;

/** Integer square root: floor(sqrt(value)); time: O(log value), space: O(1). */
public class P18 {
  public static long floorSqrt(long value) {
    if (value < 0) {
      throw new IllegalArgumentException("Square root is undefined for negative values");
    }
    long low = 0;
    long high = Math.min(value, 3037000499L) + 1;
    while (low < high) {
      long middle = low + (high - low) / 2;
      if (middle == 0 || middle <= value / middle) {
        low = middle + 1;
      } else {
        high = middle;
      }
    }
    return low - 1;
  }

  public static void main(String[] args) {
    long value = 27;
    System.out.println("Floor square root of " + value + ": " + floorSqrt(value));
  }
}
