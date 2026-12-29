package Problem_Solving_Using_Java.Bit_Manipulation;

import java.util.ArrayList;
import java.util.List;

/** 11. Select subset elements whose corresponding mask bits are set. */
public class P11 {
  public static List<Integer> subsetByMask(int[] values, long mask) {
    if (values.length > Long.SIZE) {
      throw new IllegalArgumentException("A long mask supports at most 64 elements");
    }
    List<Integer> subset = new ArrayList<>();
    for (int i = 0; i < values.length; i++) {
      if ((mask & (1L << i)) != 0) {
        subset.add(values[i]);
      }
    }
    return subset;
  }

  public static void main(String[] args) {
    int[] values = {10, 20, 30, 40};
    System.out.println("Subset for mask 1010: " + subsetByMask(values, 0b1010));
  }
}
