package Problem_Solving_Using_Java.Arrays;

public class P13 {
  /** Finds the shortest non-empty subarray with sum at least target (values must be nonnegative). */
  public static int minSubArrayLen(int target, int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    if (target <= 0) {
      throw new IllegalArgumentException("Target must be positive");
    }
    int shortest = Integer.MAX_VALUE;
    int left = 0;
    long sum = 0;
    for (int right = 0; right < values.length; right++) {
      if (values[right] < 0) {
        throw new IllegalArgumentException("Values must be nonnegative");
      }
      sum += values[right];
      while (sum >= target) {
        shortest = Math.min(shortest, right - left + 1);
        sum -= values[left++];
      }
    }
    return shortest == Integer.MAX_VALUE ? 0 : shortest;
  }

  public static void main(String[] args) {
    System.out.println("Minimum length: "
        + minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
  }
}
