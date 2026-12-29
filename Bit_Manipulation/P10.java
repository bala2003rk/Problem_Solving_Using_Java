package Problem_Solving_Using_Java.Bit_Manipulation;

/** 10. Compute XOR of every integer in the inclusive range [left, right]. */
public class P10 {
  public static int xorRange(int left, int right) {
    if (left < 0 || right < left) {
      throw new IllegalArgumentException("Require 0 <= left <= right");
    }
    return xorThrough(right) ^ (left == 0 ? 0 : xorThrough(left - 1));
  }

  private static int xorThrough(int value) {
    switch (value & 3) {
      case 0: return value;
      case 1: return 1;
      case 2: return value + 1;
      default: return 0;
    }
  }

  public static void main(String[] args) {
    System.out.println("XOR of [3, 9]: " + xorRange(3, 9));
  }
}
