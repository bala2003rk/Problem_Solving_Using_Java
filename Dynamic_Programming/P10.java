package Problem_Solving_Using_Java.Dynamic_Programming;

/** 10. Minimum scalar multiplications for a chain with the given matrix dimensions. */
public class P10 {
  public static long matrixChainOrder(int[] dimensions) {
    if (dimensions == null) throw new IllegalArgumentException("Dimensions must not be null");
    for (int dimension : dimensions)
      if (dimension <= 0) throw new IllegalArgumentException("Dimensions must be positive");
    int matrices = Math.max(0, dimensions.length - 1);
    long[][] cost = new long[matrices][matrices];
    for (int length = 2; length <= matrices; length++) {
      for (int left = 0; left + length <= matrices; left++) {
        int right = left + length - 1;
        cost[left][right] = Long.MAX_VALUE;
        for (int split = left; split < right; split++) {
          long candidate = cost[left][split] + cost[split + 1][right]
              + (long) dimensions[left] * dimensions[split + 1] * dimensions[right + 1];
          cost[left][right] = Math.min(cost[left][right], candidate);
        }
      }
    }
    return matrices < 2 ? 0 : cost[0][matrices - 1];
  }

  public static void main(String[] args) {
    System.out.println("Minimum matrix-chain multiplications = "
        + matrixChainOrder(new int[] {40, 20, 30, 10, 30}));
  }
}
