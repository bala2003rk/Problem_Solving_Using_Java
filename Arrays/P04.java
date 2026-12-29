package Problem_Solving_Using_Java.Arrays;

import java.util.HashMap;
import java.util.Map;

public class P04 {
  public static int[] twoSum(int[] values, int target) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    Map<Integer, Integer> indexByValue = new HashMap<>();
    for (int i = 0; i < values.length; i++) {
      long complement = (long) target - values[i];
      if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
        Integer complementIndex = indexByValue.get((int) complement);
        if (complementIndex != null) {
          return new int[] {complementIndex, i};
        }
      }
      indexByValue.put(values[i], i);
    }
    return new int[0];
  }

  public static void main(String[] args) {
    int[] result = twoSum(new int[] {2, 7, 11, 15}, 9);
    System.out.println("Matching indices: " + java.util.Arrays.toString(result));
  }
}
