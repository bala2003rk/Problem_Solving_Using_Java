package Problem_Solving_Using_Java.Bit_Manipulation;

/** 22. Find the smallest power of two greater than or equal to a value. */
public class P22 {
  public static int nextPowerOfTwo(int value) {
    if (value <= 1) return 1;
    if (value > (1 << 30)) {
      throw new ArithmeticException("No positive int power of two can cover this value");
    }
    int rounded = value - 1;
    rounded |= rounded >>> 1;
    rounded |= rounded >>> 2;
    rounded |= rounded >>> 4;
    rounded |= rounded >>> 8;
    rounded |= rounded >>> 16;
    return rounded + 1;
  }

  public static void main(String[] args) {
    System.out.println("Next power of two for 19: " + nextPowerOfTwo(19));
  }
}
