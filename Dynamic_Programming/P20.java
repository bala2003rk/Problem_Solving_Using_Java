package Problem_Solving_Using_Java.Dynamic_Programming;

/** 20. Minimum egg-drop trials using the maximum-floors-covered DP. */
public class P20 {
  public static int eggDrop(int eggs, int floors) {
    if (eggs < 0 || floors < 0) throw new IllegalArgumentException("Eggs and floors must be non-negative");
    if (floors == 0) return 0;
    if (eggs == 0) throw new IllegalArgumentException("At least one egg is required");
    eggs = Math.min(eggs, floors);
    long[] covered = new long[eggs + 1];
    int moves = 0;
    while (covered[eggs] < floors) {
      moves++;
      for (int egg = eggs; egg >= 1; egg--)
        covered[egg] = Math.min((long) floors, covered[egg] + covered[egg - 1] + 1);
    }
    return moves;
  }

  public static void main(String[] args) {
    System.out.println("Minimum trials for 2 eggs and 100 floors = " + eggDrop(2, 100));
  }
}
