package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 12. Rat in a Maze
 *
 * Lists paths through open cells from the top-left to bottom-right of a square maze.
 * Time: O(4^(n^2)) in the worst case; each path visits a cell at most once.
 */
public class P12 {
  public static List<String> findPaths(int[][] maze) {
    if (maze == null) throw new IllegalArgumentException("maze cannot be null");
    int n = maze.length;
    for (int[] row : maze) {
      if (row == null || row.length != n) throw new IllegalArgumentException("maze must be square");
      for (int cell : row) {
        if (cell != 0 && cell != 1) throw new IllegalArgumentException("maze cells must be 0 or 1");
      }
    }
    List<String> result = new ArrayList<>();
    if (n == 0 || maze[0][0] == 0 || maze[n - 1][n - 1] == 0) return result;
    findPaths(maze, 0, 0, new boolean[n][n], new StringBuilder(), result);
    return result;
  }

  private static void findPaths(
      int[][] maze, int row, int column, boolean[][] visited,
      StringBuilder path, List<String> result) {
    int n = maze.length;
    if (row == n - 1 && column == n - 1) {
      result.add(path.toString());
      return;
    }
    visited[row][column] = true;
    int[] rowStep = {1, 0, 0, -1};
    int[] columnStep = {0, -1, 1, 0};
    char[] direction = {'D', 'L', 'R', 'U'};
    for (int i = 0; i < direction.length; i++) {
      int nextRow = row + rowStep[i];
      int nextColumn = column + columnStep[i];
      if (nextRow < 0 || nextRow >= n || nextColumn < 0 || nextColumn >= n
          || maze[nextRow][nextColumn] == 0 || visited[nextRow][nextColumn]) continue;
      path.append(direction[i]);
      findPaths(maze, nextRow, nextColumn, visited, path, result);
      path.deleteCharAt(path.length() - 1);
    }
    visited[row][column] = false;
  }

  public static void main(String[] args) {
    int[][] maze = {{1, 0, 0, 0}, {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}};
    System.out.println(findPaths(maze));
  }
}
