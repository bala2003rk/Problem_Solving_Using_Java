package Problem_Solving_Using_Java.Recursion_Backtracking;

/**
 * 18. Josephus Problem
 *
 * Returns the 1-based survivor when every kth person is eliminated.
 * Time and stack space: O(n).
 */
public class P18 {
  public static int josephus(int people, int step) {
    if (people < 1 || step < 1) {
      throw new IllegalArgumentException("people and step must be positive");
    }
    return survivor(people, step) + 1;
  }

  private static int survivor(int people, int step) {
    if (people == 1) return 0;
    return (int) (((long) survivor(people - 1, step) + step) % people);
  }

  public static void main(String[] args) {
    System.out.println("Survivor: " + josephus(7, 3));
  }
}
