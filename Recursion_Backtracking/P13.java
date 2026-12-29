package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 13. Word Search
 *
 * Checks whether a word can be formed by adjacent (non-reused) board cells.
 * Time: O(rows * columns * 4^wordLength); recursion space: O(wordLength).
 */
public class P13 {
  public static boolean exists(char[][] board, String word) {
    if (word == null) throw new IllegalArgumentException("word cannot be null");
    if (word.isEmpty()) return true;
    if (board == null) return false;
    int columns = board.length == 0 ? 0 : board[0].length;
    for (char[] row : board) {
      if (row == null || row.length != columns) throw new IllegalArgumentException("board must be rectangular");
    }
    if (word.length() > board.length * columns) return false;
    boolean[][] visited = new boolean[board.length][columns];
    for (int row = 0; row < board.length; row++) {
      for (int column = 0; column < columns; column++) {
        if (search(board, word, 0, row, column, visited)) return true;
      }
    }
    return false;
  }

  private static boolean search(
      char[][] board, String word, int index, int row, int column, boolean[][] visited) {
    if (row < 0 || row >= board.length || column < 0 || column >= board[row].length
        || visited[row][column] || board[row][column] != word.charAt(index)) return false;
    if (index == word.length() - 1) return true;
    visited[row][column] = true;
    boolean found = search(board, word, index + 1, row + 1, column, visited)
        || search(board, word, index + 1, row - 1, column, visited)
        || search(board, word, index + 1, row, column + 1, visited)
        || search(board, word, index + 1, row, column - 1, visited);
    visited[row][column] = false;
    return found;
  }

  public static void main(String[] args) {
    char[][] board = {
      {'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}
    };
    System.out.println("ABCCED exists: " + exists(board, "ABCCED"));
  }
}
