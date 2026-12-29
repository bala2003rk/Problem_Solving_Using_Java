package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Returns the fewest intervals to remove to eliminate overlaps. */
public class P10 {
  public static int eraseOverlapIntervals(int[][] intervals) { if (intervals == null) throw new IllegalArgumentException("Intervals cannot be null"); int[][] sorted = new int[intervals.length][2]; for (int i = 0; i < intervals.length; i++) { if (intervals[i] == null || intervals[i].length < 2 || intervals[i][1] < intervals[i][0]) throw new IllegalArgumentException("Invalid interval"); sorted[i] = new int[] {intervals[i][0], intervals[i][1]}; } Arrays.sort(sorted, (a, b) -> { int c = Integer.compare(a[1], b[1]); return c != 0 ? c : Integer.compare(a[0], b[0]); }); int removed = 0, end = 0; boolean kept = false; for (int[] interval : sorted) { if (kept && interval[0] < end) removed++; else { end = interval[1]; kept = true; } } return removed; }
  public static void main(String[] args) { System.out.println("Intervals to remove: " + eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}})); }
}
