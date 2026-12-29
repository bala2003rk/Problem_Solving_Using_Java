package Problem_Solving_Using_Java.Arrays;

public class P18 {
  public static long kadane(int[] values) {
    if (values == null || values.length == 0) {
      throw new IllegalArgumentException("At least one value is required");
    }
    long bestEndingHere = values[0];
    long bestOverall = values[0];
    for (int i = 1; i < values.length; i++) {
      bestEndingHere = Math.max(values[i], bestEndingHere + values[i]);
      bestOverall = Math.max(bestOverall, bestEndingHere);
    }
    return bestOverall;
  }

  public static void main(String[] args) {
    System.out.println("Kadane maximum sum: " + kadane(new int[] {-2, -3, 4, -1, -2, 1, 5, -3}));
  }
}
