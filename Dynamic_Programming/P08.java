package Problem_Solving_Using_Java.Dynamic_Programming;

import java.util.Arrays;

/** 8. Longest strictly increasing subsequence in O(n log n) time. */
public class P08 {
  public static int lengthOfLIS(int[] numbers) {
    if (numbers == null) throw new IllegalArgumentException("Numbers must not be null");
    int[] tails = new int[numbers.length];
    int length = 0;
    for (int number : numbers) {
      int position = Arrays.binarySearch(tails, 0, length, number);
      if (position < 0) position = -position - 1;
      tails[position] = number;
      if (position == length) length++;
    }
    return length;
  }

  public static void main(String[] args) {
    System.out.println("LIS length of [10, 9, 2, 5, 3, 7, 101, 18] = "
        + lengthOfLIS(new int[] {10, 9, 2, 5, 3, 7, 101, 18}));
  }
}
