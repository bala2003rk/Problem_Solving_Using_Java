package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 3. Tower of Hanoi
 *
 * Returns the sequence of legal moves for n disks.
 * Time and output space: O(2^n).
 */
public class P03 {
  public static List<String> towerOfHanoi(int n, char from, char auxiliary, char to) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    List<String> moves = new ArrayList<>();
    moveDisks(n, from, auxiliary, to, moves);
    return moves;
  }

  private static void moveDisks(int n, char from, char auxiliary, char to, List<String> moves) {
    if (n == 0) return;
    moveDisks(n - 1, from, to, auxiliary, moves);
    moves.add(from + " -> " + to);
    moveDisks(n - 1, auxiliary, from, to, moves);
  }

  public static void main(String[] args) {
    System.out.println(towerOfHanoi(3, 'A', 'B', 'C'));
  }
}
