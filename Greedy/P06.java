package Problem_Solving_Using_Java.Greedy;
/** Determines whether the last index can be reached by forward jumps. */
public class P06 {
  public static boolean canReachEnd(int[] jumps) { if (jumps == null) throw new IllegalArgumentException("Jump array cannot be null"); if (jumps.length == 0) return false; long farthest = 0; for (int i = 0; i < jumps.length && i <= farthest; i++) { if (jumps[i] < 0) throw new IllegalArgumentException("Jump lengths cannot be negative"); farthest = Math.max(farthest, (long) i + jumps[i]); if (farthest >= jumps.length - 1) return true; } return false; }
  public static void main(String[] args) { System.out.println("Can reach the final index: " + canReachEnd(new int[] {2, 3, 1, 1, 4})); }
}
