package Problem_Solving_Using_Java.Bit_Manipulation;

/** 20. Compute the bitwise OR of every integer in [left, right]. */
public class P20 {
  public static int orRange(int left, int right) {
    if (left < 0 || right < left) {
      throw new IllegalArgumentException("Require 0 <= left <= right");
    }
    int differingBits = left ^ right;
    if (differingBits == 0) return left;
    int highestDifferingBit = Integer.SIZE - 1 - Integer.numberOfLeadingZeros(differingBits);
    int lowerBits = (1 << (highestDifferingBit + 1)) - 1;
    return left | right | lowerBits;
  }

  public static void main(String[] args) {
    System.out.println("OR of [5, 8]: " + orRange(5, 8));
  }
}
