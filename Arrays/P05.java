package Problem_Solving_Using_Java.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P05 {
  public static List<List<Integer>> threeSum(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    List<List<Integer>> triples = new ArrayList<>();
    for (int i = 0; i < sorted.length - 2; i++) {
      if (i > 0 && sorted[i] == sorted[i - 1]) {
        continue;
      }
      int left = i + 1;
      int right = sorted.length - 1;
      while (left < right) {
        long sum = (long) sorted[i] + sorted[left] + sorted[right];
        if (sum == 0) {
          triples.add(Arrays.asList(sorted[i], sorted[left], sorted[right]));
          int leftValue = sorted[left];
          int rightValue = sorted[right];
          while (left < right && sorted[left] == leftValue) {
            left++;
          }
          while (left < right && sorted[right] == rightValue) {
            right--;
          }
        } else if (sum < 0) {
          left++;
        } else {
          right--;
        }
      }
    }
    return triples;
  }

  public static void main(String[] args) {
    System.out.println("Zero-sum triples: " + threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
  }
}
