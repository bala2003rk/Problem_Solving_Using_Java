package Problem_Solving_Using_Java.Bit_Manipulation;

/** 17. Convert a non-negative integer to its binary-reflected Gray code. */
public class P17 {
  public static int grayCode(int value) {
    if (value < 0) {
      throw new IllegalArgumentException("Value must be non-negative");
    }
    return value ^ (value >>> 1);
  }

  public static void main(String[] args) {
    System.out.println("Gray code of 10: " + grayCode(10));
  }
}
