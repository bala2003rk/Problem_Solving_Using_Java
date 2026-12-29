package Problem_Solving_Using_Java.Arrays;

public class P01 {
  public static long maxSubArray(int[] values) {
    if (values == null || values.length == 0) {
      throw new IllegalArgumentException("At least one value is required");
    }
    return maxSubArray(values, 0, values.length - 1);
  }

  private static long maxSubArray(int[] values, int low, int high) {
    if (low == high) {
      return values[low];
    }
    int middle = low + (high - low) / 2;
    long left = maxSubArray(values, low, middle);
    long right = maxSubArray(values, middle + 1, high);
    long leftSum = Long.MIN_VALUE;
    long sum = 0;
    for (int i = middle; i >= low; i--) {
      sum += values[i];
      leftSum = Math.max(leftSum, sum);
    }
    long rightSum = Long.MIN_VALUE;
    sum = 0;
    for (int i = middle + 1; i <= high; i++) {
      sum += values[i];
      rightSum = Math.max(rightSum, sum);
    }
    return Math.max(Math.max(left, right), leftSum + rightSum);
  }

  public static void main(String[] args) {
    int[] values = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println("Maximum subarray sum: " + maxSubArray(values));
  }
}
