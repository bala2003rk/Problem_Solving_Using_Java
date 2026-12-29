package Problem_Solving_Using_Java.Greedy;

import java.util.Arrays;

/** Selects a maximum-size set of mutually compatible activities. */
public class P01 {
  public static int[] selectActivities(int[] start, int[] finish) {
    if (start == null || finish == null || start.length != finish.length) throw new IllegalArgumentException("Start and finish arrays must have equal lengths");
    Integer[] order = new Integer[start.length];
    for (int i = 0; i < order.length; i++) { if (finish[i] < start[i]) throw new IllegalArgumentException("Finish precedes start"); order[i] = i; }
    Arrays.sort(order, (a, b) -> { int c = Integer.compare(finish[a], finish[b]); return c != 0 ? c : Integer.compare(start[a], start[b]); });
    int[] selected = new int[start.length]; int count = 0, end = Integer.MIN_VALUE;
    for (int i : order) if (count == 0 || start[i] >= end) { selected[count++] = i; end = finish[i]; }
    return Arrays.copyOf(selected, count);
  }
  public static void main(String[] args) { System.out.println(Arrays.toString(selectActivities(new int[] {1, 3, 0, 5, 8, 5}, new int[] {2, 4, 6, 7, 9, 9}))); }
}
