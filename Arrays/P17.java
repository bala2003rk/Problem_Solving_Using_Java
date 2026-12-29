package Problem_Solving_Using_Java.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class P17 {
  public static int[][] mergeIntervals(int[][] intervals) {
    if (intervals == null) {
      throw new IllegalArgumentException("Intervals must not be null");
    }
    int[][] sorted = new int[intervals.length][];
    for (int i = 0; i < intervals.length; i++) {
      if (intervals[i] == null || intervals[i].length != 2 || intervals[i][0] > intervals[i][1]) {
        throw new IllegalArgumentException("Each interval must contain an ordered start and end");
      }
      sorted[i] = intervals[i].clone();
    }
    Arrays.sort(sorted, Comparator.comparingInt(interval -> interval[0]));
    List<int[]> merged = new ArrayList<>();
    for (int[] interval : sorted) {
      if (merged.isEmpty() || interval[0] > merged.get(merged.size() - 1)[1]) {
        merged.add(interval);
      } else {
        int[] previous = merged.get(merged.size() - 1);
        previous[1] = Math.max(previous[1], interval[1]);
      }
    }
    return merged.toArray(new int[merged.size()][]);
  }

  public static void main(String[] args) {
    int[][] merged = mergeIntervals(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}});
    System.out.println("Merged intervals: " + Arrays.deepToString(merged));
  }
}
