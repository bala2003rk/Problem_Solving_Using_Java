package Problem_Solving_Using_Java.Greedy;
/** Computes minimum schedule length with identical-task cooldowns. */
public class P09 {
  public static long leastInterval(char[] tasks, int cooldown) { if (tasks == null || cooldown < 0) throw new IllegalArgumentException("Invalid tasks or cooldown"); if (tasks.length == 0) return 0; int[] counts = new int[Character.MAX_VALUE + 1]; for (char task : tasks) counts[task]++; int maximum = 0, tied = 0; for (int count : counts) { if (count > maximum) { maximum = count; tied = 1; } else if (count == maximum) tied++; } return Math.max((long) tasks.length, (long) (maximum - 1) * (cooldown + 1L) + tied); }
  public static void main(String[] args) { System.out.println("Minimum CPU intervals: " + leastInterval(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 2)); }
}
