package Problem_Solving_Using_Java.Dynamic_Programming;

/** 21. Maximum coins from bursting balloons, using interval DP. */
public class P21 {
  public static long maxCoins(int[] balloons) {
    if (balloons == null) throw new IllegalArgumentException("Balloons must not be null");
    int n = balloons.length;
    long[] values = new long[n + 2];
    values[0] = values[n + 1] = 1;
    for (int i = 0; i < n; i++) {
      if (balloons[i] < 0) throw new IllegalArgumentException("Balloon values must be non-negative");
      values[i + 1] = balloons[i];
    }
    long[][] best = new long[n + 2][n + 2];
    for (int length = 1; length <= n; length++) {
      for (int left = 1; left + length <= n + 1; left++) {
        int right = left + length - 1;
        for (int last = left; last <= right; last++)
          best[left][right] = Math.max(best[left][right],
              values[left - 1] * values[last] * values[right + 1]
                  + best[left][last - 1] + best[last + 1][right]);
      }
    }
    return best[1][n];
  }

  public static void main(String[] args) {
    System.out.println("Maximum coins from [3, 1, 5, 8] = " + maxCoins(new int[] {3, 1, 5, 8}));
  }
}
