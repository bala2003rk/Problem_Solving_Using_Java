package Problem_Solving_Using_Java.Bit_Manipulation;

import java.util.ArrayList;
import java.util.List;

/** 18. Generate the power set of the supplied values. */
public class P18 {
  public static List<List<Integer>> powerSet(int[] values) {
    List<List<Integer>> subsets = new ArrayList<>();
    subsets.add(new ArrayList<Integer>());
    for (int value : values) {
      int existingCount = subsets.size();
      for (int i = 0; i < existingCount; i++) {
        List<Integer> extended = new ArrayList<>(subsets.get(i));
        extended.add(value);
        subsets.add(extended);
      }
    }
    return subsets;
  }

  public static void main(String[] args) {
    System.out.println("Power set of [1, 2, 3]: " + powerSet(new int[] {1, 2, 3}));
  }
}
