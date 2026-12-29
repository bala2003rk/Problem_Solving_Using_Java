package Problem_Solving_Using_Java.Arrays;

import java.util.ArrayList;
import java.util.List;

public class P24 {
  public static List<Integer> spiralOrder(int[][] matrix) {
    if (matrix == null) {
      throw new IllegalArgumentException("Matrix must not be null");
    }
    List<Integer> order = new ArrayList<>();
    if (matrix.length == 0) {
      return order;
    }
    if (matrix[0] == null) {
      throw new IllegalArgumentException("Matrix rows must not be null");
    }
    int columns = matrix[0].length;
    for (int[] row : matrix) {
      if (row == null || row.length != columns) {
        throw new IllegalArgumentException("Matrix must be rectangular");
      }
    }
    int top = 0;
    int bottom = matrix.length - 1;
    int left = 0;
    int right = columns - 1;
    while (top <= bottom && left <= right) {
      for (int column = left; column <= right; column++) {
        order.add(matrix[top][column]);
      }
      top++;
      for (int row = top; row <= bottom; row++) {
        order.add(matrix[row][right]);
      }
      right--;
      if (top <= bottom) {
        for (int column = right; column >= left; column--) {
          order.add(matrix[bottom][column]);
        }
        bottom--;
      }
      if (left <= right) {
        for (int row = bottom; row >= top; row--) {
          order.add(matrix[row][left]);
        }
        left++;
      }
    }
    return order;
  }

  public static void main(String[] args) {
    int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    System.out.println("Spiral order: " + spiralOrder(matrix));
  }
}
