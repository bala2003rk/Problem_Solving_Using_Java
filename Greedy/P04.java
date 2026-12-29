package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Schedules profitable unit-duration jobs by deadline. */
public class P04 {
  public static final class Job {
    public final String id;
    public final int deadline;
    public final int profit;

    public Job(String id, int deadline, int profit) {
      this.id = id;
      this.deadline = deadline;
      this.profit = profit;
    }

    @Override
    public String toString() {
      return id;
    }
  }

  public static List<Job> scheduleJobs(Job[] jobs) {
    if (jobs == null) throw new IllegalArgumentException("Jobs cannot be null");
    Job[] sorted = jobs.clone();
    for (Job job : sorted)
      if (job == null || job.id == null || job.deadline < 0)
        throw new IllegalArgumentException("Invalid job");
    Arrays.sort(sorted, (a, b) -> {
      int byProfit = Integer.compare(b.profit, a.profit);
      return byProfit != 0 ? byProfit : a.id.compareTo(b.id);
    });

    int maxDeadline = 0;
    for (Job job : sorted) maxDeadline = Math.max(maxDeadline, Math.min(job.deadline, jobs.length));
    int[] parent = new int[maxDeadline + 1];
    for (int slot = 0; slot <= maxDeadline; slot++) parent[slot] = slot;
    Job[] slots = new Job[maxDeadline + 1];
    for (Job job : sorted) {
      if (job.profit <= 0) continue;
      int slot = find(parent, Math.min(job.deadline, maxDeadline));
      if (slot > 0) {
        slots[slot] = job;
        parent[slot] = find(parent, slot - 1);
      }
    }
    List<Job> result = new ArrayList<>();
    for (int slot = 1; slot < slots.length; slot++)
      if (slots[slot] != null) result.add(slots[slot]);
    return result;
  }

  private static int find(int[] parent, int slot) {
    int root = slot;
    while (parent[root] != root) root = parent[root];
    while (parent[slot] != slot) {
      int next = parent[slot];
      parent[slot] = root;
      slot = next;
    }
    return root;
  }

  public static void main(String[] args) {
    List<Job> scheduled = scheduleJobs(new Job[] {
        new Job("a", 2, 100), new Job("b", 1, 19), new Job("c", 2, 27),
        new Job("d", 1, 25), new Job("e", 3, 15)
    });
    int profit = 0;
    for (Job job : scheduled) profit += job.profit;
    System.out.println("Scheduled jobs: " + scheduled + ", total profit: " + profit);
  }
}
