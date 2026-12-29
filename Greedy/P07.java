package Problem_Solving_Using_Java.Greedy;
/** Computes the fewest jumps to reach the final index, or -1 if impossible. */
public class P07 {
  public static int minimumJumps(int[] jumps) { if (jumps == null) throw new IllegalArgumentException("Jump array cannot be null"); if (jumps.length <= 1) return 0; long currentEnd = 0, farthest = 0; int count = 0; for (int i = 0; i < jumps.length - 1; i++) { if (jumps[i] < 0) throw new IllegalArgumentException("Jump lengths cannot be negative"); farthest = Math.max(farthest, (long) i + jumps[i]); if (i == currentEnd) { if (farthest == currentEnd) return -1; currentEnd = farthest; count++; if (currentEnd >= jumps.length - 1) return count; } } return -1; }
  public static void main(String[] args) { System.out.println("Minimum jumps: " + minimumJumps(new int[] {2, 3, 1, 1, 4})); }
}
