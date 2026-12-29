package Problem_Solving_Using_Java.Arrays;

import java.util.HashSet;
import java.util.Set;

public class P03 {
  public static boolean containsDuplicate(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    Set<Integer> seen = new HashSet<>();
    for (int value : values) {
      if (!seen.add(value)) {
        return true;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    System.out.println("Contains duplicate: " + containsDuplicate(new int[] {1, 2, 3, 1}));
  }
}
