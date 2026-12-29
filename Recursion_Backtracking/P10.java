package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 10. N-Queens
 *
 * Places n queens so none share a row, column, or diagonal.
 * Time: O(n!); output space depends on the number of solutions.
 */
public class P10 {
  public static List<List<String>> solveNQueens(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    List<List<String>> result = new ArrayList<>();
    char[][] board = new char[n][n];
    for (char[] row : board) Arrays.fill(row, '.');
    placeQueen(0, board, new boolean[n], new boolean[2 * n], new boolean[2 * n], result);
    return result;
  }

  private static void placeQueen(
      int row, char[][] board, boolean[] columns, boolean[] diagonals,
      boolean[] antiDiagonals, List<List<String>> result) {
    int n = board.length;
    if (row == n) {
      List<String> solution = new ArrayList<>();
      for (char[] line : board) solution.add(new String(line));
      result.add(solution);
      return;
    }
    for (int column = 0; column < n; column++) {
      int diagonal = row - column + n;
      int antiDiagonal = row + column;
      if (columns[column] || diagonals[diagonal] || antiDiagonals[antiDiagonal]) continue;
      board[row][column] = 'Q';
      columns[column] = diagonals[diagonal] = antiDiagonals[antiDiagonal] = true;
      placeQueen(row + 1, board, columns, diagonals, antiDiagonals, result);
      board[row][column] = '.';
      columns[column] = diagonals[diagonal] = antiDiagonals[antiDiagonal] = false;
    }
  }

  public static void main(String[] args) {
    System.out.println(solveNQueens(4));
  }
}
