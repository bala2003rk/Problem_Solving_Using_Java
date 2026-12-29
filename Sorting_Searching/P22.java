package Problem_Solving_Using_Java.Sorting_Searching;

/** Minimum maximum workload for contiguous painter assignments. */
public class P22 {
  public static long minimumTime(int[] boards, int painters) {
    if (painters <= 0 || boards.length == 0 || painters > boards.length) {
      return -1;
    }
    long low = 0;
    long high = 0;
    for (int length : boards) {
      if (length < 0) {
        throw new IllegalArgumentException("Board lengths cannot be negative");
      }
      low = Math.max(low, length);
      high += length;
    }
    while (low < high) {
      long limit = low + (high - low) / 2;
      if (requiredPainters(boards, limit) <= painters) {
        high = limit;
      } else {
        low = limit + 1;
      }
    }
    return low;
  }

  private static int requiredPainters(int[] boards, long limit) {
    int painters = 1;
    long painted = 0;
    for (int length : boards) {
      if (painted + length > limit) {
        painters++;
        painted = length;
      } else {
        painted += length;
      }
    }
    return painters;
  }

  public static void main(String[] args) {
    int[] boards = {10, 20, 30, 40};
    System.out.println("Minimum time for 2 painters: " + minimumTime(boards, 2));
  }
}
