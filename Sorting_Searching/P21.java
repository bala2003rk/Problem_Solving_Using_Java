package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Maximizes the minimum distance between cows; returns -1 for invalid requests. */
public class P21 {
  public static long maxMinimumDistance(int[] stalls, int cows) {
    if (cows < 1 || cows > stalls.length) {
      return -1;
    }
    int[] sorted = stalls.clone();
    Arrays.sort(sorted);
    if (cows == 1) {
      return 0;
    }
    long low = 0;
    long high = (long) sorted[sorted.length - 1] - sorted[0];
    while (low < high) {
      long distance = low + (high - low + 1) / 2;
      if (canPlace(sorted, cows, distance)) {
        low = distance;
      } else {
        high = distance - 1;
      }
    }
    return low;
  }

  private static boolean canPlace(int[] stalls, int cows, long distance) {
    int placed = 1;
    long last = stalls[0];
    for (int i = 1; i < stalls.length && placed < cows; i++) {
      if ((long) stalls[i] - last >= distance) {
        placed++;
        last = stalls[i];
      }
    }
    return placed >= cows;
  }

  public static void main(String[] args) {
    int[] stalls = {1, 2, 8, 4, 9};
    System.out.println("Maximum minimum distance for 3 cows: " + maxMinimumDistance(stalls, 3));
  }
}
