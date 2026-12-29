package Problem_Solving_Using_Java.Arrays;

public class P21 {
  /** Finds the repeated value in an array of length n + 1 with values in [1, n]. */
  public static int findDuplicate(int[] values) {
    if (values == null || values.length < 2) {
      throw new IllegalArgumentException("At least two values are required");
    }
    int maximum = values.length - 1;
    for (int value : values) {
      if (value < 1 || value > maximum) {
        throw new IllegalArgumentException("Values must be in the range 1 through n");
      }
    }
    int slow = values[0];
    int fast = values[0];
    do {
      slow = values[slow];
      fast = values[values[fast]];
    } while (slow != fast);
    slow = values[0];
    while (slow != fast) {
      slow = values[slow];
      fast = values[fast];
    }
    return slow;
  }

  public static void main(String[] args) {
    System.out.println("Duplicate value: " + findDuplicate(new int[] {1, 3, 4, 2, 2}));
  }
}
