package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.Arrays;

/** Unit-time job scheduling with deadlines; returns the maximum achievable profit. */
public class P23 {
  private static final class Job {
    final int deadline;
    final int profit;

    Job(int deadline, int profit) {
      this.deadline = deadline;
      this.profit = profit;
    }
  }

  public static long maxProfit(int[] deadlines, int[] profits) {
    if (deadlines.length != profits.length) {
      throw new IllegalArgumentException("Deadlines and profits must have equal lengths");
    }
    Job[] jobs = new Job[deadlines.length];
    for (int i = 0; i < jobs.length; i++) {
      jobs[i] = new Job(deadlines[i], profits[i]);
    }
    Arrays.sort(jobs, (a, b) -> Integer.compare(b.profit, a.profit));
    int[] parent = new int[jobs.length + 1];
    for (int i = 0; i < parent.length; i++) {
      parent[i] = i;
    }
    long totalProfit = 0;
    for (Job job : jobs) {
      if (job.deadline <= 0 || job.profit <= 0) {
        continue;
      }
      int slot = find(parent, Math.min(job.deadline, jobs.length));
      if (slot > 0) {
        totalProfit += job.profit;
        parent[slot] = find(parent, slot - 1);
      }
    }
    return totalProfit;
  }

  private static int find(int[] parent, int slot) {
    if (parent[slot] != slot) {
      parent[slot] = find(parent, parent[slot]);
    }
    return parent[slot];
  }

  public static void main(String[] args) {
    int[] deadlines = {2, 1, 2, 1, 3};
    int[] profits = {100, 19, 27, 25, 15};
    System.out.println("Maximum job profit: " + maxProfit(deadlines, profits));
  }
}
