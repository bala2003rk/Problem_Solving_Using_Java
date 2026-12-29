package Problem_Solving_Using_Java.Arrays;

public class P01 {
  public static long maxSubArray(int[] values) {
    if (values == null || values.length == 0) {
      throw new IllegalArgumentException("At least one value is required");
    }
    long best = values[0];
    long current = values[0];
    for (int i = 1; i < values.length; i++) {
      current = Math.max(values[i], current + values[i]);
      best = Math.max(best, current);
    }
    return best;
  }

  public static void main(String[] args) {
    int[] values = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println("Maximum subarray sum: " + maxSubArray(values));
  }
}
