package Problem_Solving_Using_Java.Arrays;

import java.util.HashMap;
import java.util.Map;

public class P14 {
  public static long subarraySum(int[] values, int target) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    Map<Long, Long> prefixFrequencies = new HashMap<>();
    prefixFrequencies.put(0L, 1L);
    long prefixSum = 0;
    long count = 0;
    for (int value : values) {
      prefixSum += value;
      count += prefixFrequencies.getOrDefault(prefixSum - target, 0L);
      prefixFrequencies.put(prefixSum, prefixFrequencies.getOrDefault(prefixSum, 0L) + 1);
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println("Subarrays summing to 2: "
        + subarraySum(new int[] {1, 1, 1}, 2));
  }
}
