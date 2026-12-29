package Problem_Solving_Using_Java.Dynamic_Programming;

/** 2. Count ways to climb n stairs using steps of one or two. */
public class P02 {
  public static long climbStairs(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    long oneStepBefore = 1;
    long twoStepsBefore = 1;
    for (int step = 2; step <= n; step++) {
      long ways = oneStepBefore + twoStepsBefore;
      twoStepsBefore = oneStepBefore;
      oneStepBefore = ways;
    }
    return oneStepBefore;
  }

  public static void main(String[] args) {
    System.out.println("Ways to climb 5 stairs = " + climbStairs(5));
  }
}
