package Problem_Solving_Using_Java.Dynamic_Programming;

/** 3. 0-1 knapsack: each item may be selected at most once. */
public class P03 {
  public static int knapsack(int[] weights, int[] values, int capacity) {
    if (weights == null || values == null || weights.length != values.length || capacity < 0)
      throw new IllegalArgumentException("Invalid items or capacity");
    int[] best = new int[capacity + 1];
    for (int i = 0; i < weights.length; i++) {
      if (weights[i] < 0 || values[i] < 0) throw new IllegalArgumentException("Invalid item");
      for (int space = capacity; space >= weights[i]; space--)
        best[space] = Math.max(best[space], best[space - weights[i]] + values[i]);
    }
    return best[capacity];
  }

  public static void main(String[] args) {
    int[] weights = {1, 3, 4, 5};
    int[] values = {1, 4, 5, 7};
    System.out.println("Maximum 0-1 knapsack value = " + knapsack(weights, values, 7));
  }
}
