package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 19. Print All Paths
 *
 * Lists every right/down path from the top-left to bottom-right of a grid.
 * There are binomial(rows + columns - 2, rows - 1) paths for a non-empty grid.
 */
public class P19 {
  public static List<String> allPaths(int rows, int columns) {
    if (rows < 0 || columns < 0) throw new IllegalArgumentException("dimensions must be non-negative");
    List<String> result = new ArrayList<>();
    if (rows == 0 || columns == 0) return result;
    buildPaths(0, 0, rows, columns, new StringBuilder(), result);
    return result;
  }

  private static void buildPaths(
      int row, int column, int rows, int columns, StringBuilder path, List<String> result) {
    if (row == rows - 1 && column == columns - 1) {
      result.add(path.toString());
      return;
    }
    if (column + 1 < columns) {
      path.append('R');
      buildPaths(row, column + 1, rows, columns, path, result);
      path.deleteCharAt(path.length() - 1);
    }
    if (row + 1 < rows) {
      path.append('D');
      buildPaths(row + 1, column, rows, columns, path, result);
      path.deleteCharAt(path.length() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println(allPaths(3, 3));
  }
}
