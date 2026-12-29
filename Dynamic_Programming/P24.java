package Problem_Solving_Using_Java.Dynamic_Programming;

/** 24. Count paths through a grid, moving only right or down. */
public class P24 {
  public static long uniquePaths(int rows, int columns) {
    if (rows < 0 || columns < 0) throw new IllegalArgumentException("Grid dimensions must be non-negative");
    if (rows == 0 || columns == 0) return 0;
    long[] paths = new long[columns];
    java.util.Arrays.fill(paths, 1);
    for (int row = 1; row < rows; row++)
      for (int column = 1; column < columns; column++)
        paths[column] += paths[column - 1];
    return paths[columns - 1];
  }

  public static void main(String[] args) {
    System.out.println("Unique paths in a 3 x 7 grid = " + uniquePaths(3, 7));
  }
}
