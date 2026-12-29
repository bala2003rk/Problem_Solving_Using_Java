package Problem_Solving_Using_Java.Dynamic_Programming;

/** 4. Unbounded knapsack: each item may be selected repeatedly. */
public class P04 {
  public static int unboundedKnapsack(int[] weights, int[] values, int capacity) {
    if (weights == null || values == null || weights.length != values.length || capacity < 0)
      throw new IllegalArgumentException("Invalid items or capacity");
    int[] best = new int[capacity + 1];
    for (int i = 0; i < weights.length; i++) {
      if (weights[i] <= 0 || values[i] < 0) throw new IllegalArgumentException("Invalid item");
      for (int space = weights[i]; space <= capacity; space++)
        best[space] = Math.max(best[space], best[space - weights[i]] + values[i]);
    }
    return best[capacity];
  }

  public static void main(String[] args) {
    int[] weights = {2, 3, 4};
    int[] values = {4, 5, 7};
    System.out.println("Maximum unbounded knapsack value = " + unboundedKnapsack(weights, values, 7));
  }
}
