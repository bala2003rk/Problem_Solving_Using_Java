package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 11. Sudoku Solver
 *
 * Solves a 9x9 Sudoku board in place; '.' denotes an empty cell.
 * Worst-case time is O(9^e), where e is the number of empty cells.
 */
public class P11 {
  public static boolean solveSudoku(char[][] board) {
    if (board == null || board.length != 9) {
      throw new IllegalArgumentException("board must be 9x9");
    }
    for (char[] row : board) {
      if (row == null || row.length != 9) throw new IllegalArgumentException("board must be 9x9");
    }
    if (!isValidBoard(board)) return false;
    return fillSudoku(board);
  }

  private static boolean isValidBoard(char[][] board) {
    for (int row = 0; row < 9; row++) {
      for (int column = 0; column < 9; column++) {
        char value = board[row][column];
        if (value == '.') continue;
        if (value < '1' || value > '9') return false;
        board[row][column] = '.';
        boolean valid = canPlace(board, row, column, value);
        board[row][column] = value;
        if (!valid) return false;
      }
    }
    return true;
  }

  private static boolean fillSudoku(char[][] board) {
    int bestRow = -1;
    int bestColumn = -1;
    int fewestCandidates = 10;
    for (int row = 0; row < 9; row++) {
      for (int column = 0; column < 9; column++) {
        if (board[row][column] != '.') continue;
        int count = 0;
        for (char digit = '1'; digit <= '9'; digit++) {
          if (canPlace(board, row, column, digit)) count++;
        }
        if (count < fewestCandidates) {
          fewestCandidates = count;
          bestRow = row;
          bestColumn = column;
        }
      }
    }
    if (bestRow == -1) return true;
    if (fewestCandidates == 0) return false;
    for (char digit = '1'; digit <= '9'; digit++) {
      if (!canPlace(board, bestRow, bestColumn, digit)) continue;
      board[bestRow][bestColumn] = digit;
      if (fillSudoku(board)) return true;
      board[bestRow][bestColumn] = '.';
    }
    return false;
  }

  private static boolean canPlace(char[][] board, int row, int column, char digit) {
    for (int i = 0; i < 9; i++) {
      if (board[row][i] == digit || board[i][column] == digit) return false;
    }
    int boxRow = row / 3 * 3;
    int boxColumn = column / 3 * 3;
    for (int r = boxRow; r < boxRow + 3; r++) {
      for (int c = boxColumn; c < boxColumn + 3; c++) {
        if (board[r][c] == digit) return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    char[][] board = {
      {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
      {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
      {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
      {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
      {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
      {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
      {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
      {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
      {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
    };
    System.out.println("Solved: " + solveSudoku(board));
    for (char[] row : board) System.out.println(new String(row));
  }
}
