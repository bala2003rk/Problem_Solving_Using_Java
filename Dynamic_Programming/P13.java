package Problem_Solving_Using_Java.Dynamic_Programming;

/** 13. Subset-sum decision for non-negative integers. */
public class P13 {
  public static boolean subsetSum(int[] numbers, int target) {
    if (numbers == null || target < 0) throw new IllegalArgumentException("Invalid numbers or target");
    if (target == Integer.MAX_VALUE) throw new IllegalArgumentException("Subset-sum target is too large");
    boolean[] possible = new boolean[target + 1];
    possible[0] = true;
    for (int number : numbers) {
      if (number < 0) throw new IllegalArgumentException("Numbers must be non-negative");
      for (int sum = target; sum >= number; sum--)
        possible[sum] |= possible[sum - number];
    }
    return possible[target];
  }

  public static void main(String[] args) {
    System.out.println("Can [3, 34, 4, 12, 5, 2] sum to 9? "
        + subsetSum(new int[] {3, 34, 4, 12, 5, 2}, 9));
  }
}
