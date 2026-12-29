package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 23. Knights Tour
 *
 * Finds an open knight's tour beginning at the top-left square; unvisited cells are -1.
 * Backtracking is exponential in the number of board squares.
 */
public class P23 {
  private static final int[] ROW_STEP = {2, 1, -1, -2, -2, -1, 1, 2};
  private static final int[] COLUMN_STEP = {1, 2, 2, 1, -1, -2, -2, -1};

  public static int[][] knightsTour(int size) {
    if (size < 0) throw new IllegalArgumentException("size must be non-negative");
    int[][] board = new int[size][size];
    for (int[] row : board) java.util.Arrays.fill(row, -1);
    if (size == 0) return board;
    board[0][0] = 0;
    return visit(board, 0, 0, 1) ? board : null;
  }

  private static boolean visit(int[][] board, int row, int column, int step) {
    int size = board.length;
    if (step == size * size) return true;
    List<int[]> nextMoves = new ArrayList<>();
    for (int move = 0; move < ROW_STEP.length; move++) {
      int nextRow = row + ROW_STEP[move];
      int nextColumn = column + COLUMN_STEP[move];
      if (isAvailable(board, nextRow, nextColumn)) {
        nextMoves.add(new int[] {nextRow, nextColumn, onwardMoves(board, nextRow, nextColumn)});
      }
    }
    nextMoves.sort(Comparator.comparingInt(move -> move[2]));
    for (int[] next : nextMoves) {
      board[next[0]][next[1]] = step;
      if (visit(board, next[0], next[1], step + 1)) return true;
      board[next[0]][next[1]] = -1;
    }
    return false;
  }

  private static int onwardMoves(int[][] board, int row, int column) {
    int count = 0;
    for (int move = 0; move < ROW_STEP.length; move++) {
      if (isAvailable(board, row + ROW_STEP[move], column + COLUMN_STEP[move])) count++;
    }
    return count;
  }

  private static boolean isAvailable(int[][] board, int row, int column) {
    return row >= 0 && row < board.length && column >= 0 && column < board.length
        && board[row][column] == -1;
  }

  public static void main(String[] args) {
    int[][] tour = knightsTour(5);
    if (tour == null) {
      System.out.println("No tour found");
    } else {
      for (int[] row : tour) System.out.println(java.util.Arrays.toString(row));
    }
  }
}
