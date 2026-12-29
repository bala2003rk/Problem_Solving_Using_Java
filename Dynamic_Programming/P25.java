package Problem_Solving_Using_Java.Dynamic_Programming;

/** 25. Minimum top-left to bottom-right path sum using O(columns) extra space. */
public class P25 {
  public static long minPathSum(int[][] grid) {
    if (grid == null) throw new IllegalArgumentException("Grid must not be null");
    if (grid.length == 0) return 0;
    if (grid[0] == null) throw new IllegalArgumentException("Rows must not be null");
    int columns = grid[0].length;
    if (columns == 0) return 0;
    long[] best = new long[columns];
    for (int row = 0; row < grid.length; row++) {
      if (grid[row] == null || grid[row].length != columns)
        throw new IllegalArgumentException("Grid must be rectangular");
      for (int column = 0; column < columns; column++) {
        if (row == 0 && column == 0) best[column] = grid[row][column];
        else if (row == 0) best[column] = best[column - 1] + grid[row][column];
        else if (column == 0) best[column] += grid[row][column];
        else best[column] = Math.min(best[column], best[column - 1]) + grid[row][column];
      }
    }
    return best[columns - 1];
  }

  public static void main(String[] args) {
    int[][] grid = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
    System.out.println("Minimum path sum = " + minPathSum(grid));
  }
}
