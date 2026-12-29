package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.ArrayDeque;
import java.util.Deque;

/** 19. Largest all-'1' rectangle in a binary matrix. */
public class P19 {
  public static int maximalRectangle(char[][] matrix) {
    if (matrix == null) throw new IllegalArgumentException("Matrix must not be null");
    if (matrix.length == 0) return 0;
    if (matrix[0] == null) throw new IllegalArgumentException("Rows must not be null");
    int columns = matrix[0].length;
    int[] heights = new int[columns];
    int maximum = 0;
    for (char[] row : matrix) {
      if (row == null || row.length != columns) throw new IllegalArgumentException("Matrix must be rectangular");
      for (int column = 0; column < columns; column++) {
        if (row[column] != '0' && row[column] != '1')
          throw new IllegalArgumentException("Matrix must contain only '0' and '1'");
        heights[column] = row[column] == '1' ? heights[column] + 1 : 0;
      }
      Deque<Integer> stack = new ArrayDeque<>();
      for (int column = 0; column <= columns; column++) {
        int height = column == columns ? 0 : heights[column];
        while (!stack.isEmpty() && heights[stack.peek()] > height) {
          int bar = stack.pop();
          int width = stack.isEmpty() ? column : column - stack.peek() - 1;
          maximum = Math.max(maximum, heights[bar] * width);
        }
        stack.push(column);
      }
    }
    return maximum;
  }

  public static void main(String[] args) {
    char[][] matrix = {
        {'1', '0', '1', '0', '0'},
        {'1', '0', '1', '1', '1'},
        {'1', '1', '1', '1', '1'},
        {'1', '0', '0', '1', '0'}
    };
    System.out.println("Largest rectangle area = " + maximalRectangle(matrix));
  }
}
