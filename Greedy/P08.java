package Problem_Solving_Using_Java.Greedy;
/** Finds a gas-station start index for a complete circuit, or -1. */
public class P08 {
  public static int canCompleteCircuit(int[] gas, int[] cost) { if (gas == null || cost == null || gas.length != cost.length) throw new IllegalArgumentException("Gas and cost arrays must have equal lengths"); long total = 0, tank = 0; int start = 0; for (int i = 0; i < gas.length; i++) { if (gas[i] < 0 || cost[i] < 0) throw new IllegalArgumentException("Gas and costs must be nonnegative"); long diff = (long) gas[i] - cost[i]; total += diff; tank += diff; if (tank < 0) { start = i + 1; tank = 0; } } return total >= 0 && start < gas.length ? start : -1; }
  public static void main(String[] args) { System.out.println("Valid circuit start: " + canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2})); }
}
