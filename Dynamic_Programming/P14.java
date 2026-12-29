package Problem_Solving_Using_Java.Dynamic_Programming;

/** 14. Minimize the difference between two subset sums. */
public class P14 {
  public static int minimumPartitionDifference(int[] numbers) {
    if (numbers == null) throw new IllegalArgumentException("Numbers must not be null");
    long total = 0;
    for (int number : numbers) {
      if (number < 0) throw new IllegalArgumentException("Numbers must be non-negative");
      total += number;
    }
    long half = total / 2;
    if (half >= Integer.MAX_VALUE) throw new IllegalArgumentException("Subset-sum target is too large");
    boolean[] possible = new boolean[(int) half + 1];
    possible[0] = true;
    for (int number : numbers)
      for (int sum = possible.length - 1; sum >= number; sum--)
        possible[sum] |= possible[sum - number];
    for (int sum = possible.length - 1; sum >= 0; sum--)
      if (possible[sum]) return (int) (total - 2L * sum);
    return 0;
  }

  public static void main(String[] args) {
    System.out.println("Minimum partition difference for [1, 6, 11, 5] = "
        + minimumPartitionDifference(new int[] {1, 6, 11, 5}));
  }
}
