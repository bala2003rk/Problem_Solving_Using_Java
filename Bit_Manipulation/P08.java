package Problem_Solving_Using_Java.Bit_Manipulation;

/** 8. Find two values occurring once when all others occur twice. */
public class P08 {
  public static int[] findTwoSingleNumbers(int[] values) {
    int combinedXor = 0;
    for (int value : values) {
      combinedXor ^= value;
    }
    if (combinedXor == 0) {
      throw new IllegalArgumentException("Input must contain two distinct single values");
    }

    int distinguishingBit = combinedXor & -combinedXor;
    int first = 0;
    int second = 0;
    for (int value : values) {
      if ((value & distinguishingBit) == 0) {
        first ^= value;
      } else {
        second ^= value;
      }
    }
    return new int[] {first, second};
  }

  public static void main(String[] args) {
    int[] singles = findTwoSingleNumbers(new int[] {2, 4, 7, 9, 2, 4});
    System.out.println("Single values: " + singles[0] + " and " + singles[1]);
  }
}
