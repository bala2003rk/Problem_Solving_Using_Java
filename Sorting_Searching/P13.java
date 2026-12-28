package Problem_Solving_Using_Java.Sorting_Searching;

/**
 * 13. Find First and Last Position
 *
 * Approach: identify input/output, choose the appropriate technique, and trace edge cases.
 * Complexity: depends on the chosen solution; analyze time and extra space explicitly.
 */
public class P13 {
  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    java.util.Arrays.sort(values);
    System.out.println("Sorted: " + java.util.Arrays.toString(values));
  }
}
