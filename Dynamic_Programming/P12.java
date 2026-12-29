package Problem_Solving_Using_Java.Dynamic_Programming;

/** 12. Determine whether non-negative numbers can be split into equal-sum subsets. */
public class P12 {
  public static boolean canPartition(int[] numbers) {
    if (numbers == null) throw new IllegalArgumentException("Numbers must not be null");
    long total = 0;
    for (int number : numbers) {
      if (number < 0) throw new IllegalArgumentException("Numbers must be non-negative");
      total += number;
    }
    if ((total & 1) != 0) return false;
    long target = total / 2;
    if (target >= Integer.MAX_VALUE) throw new IllegalArgumentException("Subset-sum target is too large");
    boolean[] possible = new boolean[(int) target + 1];
    possible[0] = true;
    for (int number : numbers)
      for (int sum = possible.length - 1; sum >= number; sum--)
        possible[sum] |= possible[sum - number];
    return possible[(int) target];
  }

  public static void main(String[] args) {
    System.out.println("Can [1, 5, 11, 5] be partitioned equally? "
        + canPartition(new int[] {1, 5, 11, 5}));
  }
}
