package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.math.BigInteger;

/**
 * 16. Unique Paths
 *
 * Counts paths through an empty rows-by-columns grid, moving only right or down.
 * Time and memo space: O(rows * columns).
 */
public class P16 {
  public static BigInteger uniquePaths(int rows, int columns) {
    if (rows < 0 || columns < 0) throw new IllegalArgumentException("dimensions must be non-negative");
    if (rows == 0 || columns == 0) return BigInteger.ZERO;
    return countPaths(rows - 1, columns - 1, new BigInteger[rows][columns]);
  }

  private static BigInteger countPaths(int row, int column, BigInteger[][] memo) {
    if (row == 0 || column == 0) return BigInteger.ONE;
    if (memo[row][column] == null) {
      memo[row][column] =
          countPaths(row - 1, column, memo).add(countPaths(row, column - 1, memo));
    }
    return memo[row][column];
  }

  public static void main(String[] args) {
    System.out.println("3x7 grid: " + uniquePaths(3, 7));
  }
}
