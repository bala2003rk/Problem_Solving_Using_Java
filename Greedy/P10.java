package Problem_Solving_Using_Java.Greedy;

/**
 * 10. Non-overlapping Intervals
 *
 * Approach: identify input/output, choose the appropriate technique, and trace edge cases.
 * Complexity: depends on the chosen solution; analyze time and extra space explicitly.
 */
public class P10 {
  public static void main(String[] args) {
    int[] activities = {1, 3, 2, 5};
    java.util.Arrays.sort(activities);
    System.out.println("Greedy sorted input: " + java.util.Arrays.toString(activities));
  }
}
