package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Searches a matrix sorted row-wise as one flattened ascending array. */
public class P19 {
  public static boolean searchMatrix(int[][] matrix, int target) {
    if (matrix.length == 0 || matrix[0].length == 0) {
      return false;
    }
    int columns = matrix[0].length;
    for (int[] row : matrix) {
      if (row.length != columns) {
        throw new IllegalArgumentException("Matrix must be rectangular");
      }
    }
    long low = 0;
    long high = (long) matrix.length * columns - 1;
    while (low <= high) {
      long middle = low + (high - low) / 2;
      int value = matrix[(int) (middle / columns)][(int) (middle % columns)];
      if (value == target) {
        return true;
      }
      if (value < target) {
        low = middle + 1;
      } else {
        high = middle - 1;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int[][] matrix = {{1, 3, 5}, {7, 9, 11}};
    System.out.println("Matrix: " + Arrays.deepToString(matrix));
    System.out.println("Contains 9: " + searchMatrix(matrix, 9));
  }
}
