package Problem_Solving_Using_Java.Sorting_Searching;

/**
 * 24. Median of Sorted Arrays
 *
 * Approach: identify input/output, choose the appropriate technique, and trace edge cases.
 * Complexity: depends on the chosen solution; analyze time and extra space explicitly.
 */
public class P24 {
  public static void main(String[] args) {
    int[] values = {5, 2, 9, 1, 5};
    java.util.Arrays.sort(values);
    System.out.println("Sorted: " + java.util.Arrays.toString(values));
  }
}
