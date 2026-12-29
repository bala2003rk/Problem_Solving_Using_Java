package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Fractional knapsack: takes items in descending value-to-weight ratio. */
public class P02 {
  private static final class Item { final double weight, value; Item(double w, double v) { weight = w; value = v; } }
  public static double maximumValue(double[] weights, double[] values, double capacity) {
    if (weights == null || values == null || weights.length != values.length || capacity < 0 || !Double.isFinite(capacity)) throw new IllegalArgumentException("Invalid items or capacity");
    Item[] items = new Item[weights.length];
    for (int i = 0; i < weights.length; i++) { if (weights[i] <= 0 || values[i] < 0 || !Double.isFinite(weights[i]) || !Double.isFinite(values[i])) throw new IllegalArgumentException("Invalid item"); items[i] = new Item(weights[i], values[i]); }
    Arrays.sort(items, (a, b) -> Double.compare(b.value / b.weight, a.value / a.weight));
    double total = 0; for (Item item : items) { if (capacity == 0) break; double take = Math.min(capacity, item.weight); total += take * item.value / item.weight; capacity -= take; } return total;
  }
  public static void main(String[] args) { System.out.printf("Maximum fractional-knapsack value: %.2f%n", maximumValue(new double[] {10, 20, 30}, new double[] {60, 100, 120}, 50)); }
}
