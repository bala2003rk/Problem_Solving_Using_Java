package Problem_Solving_Using_Java.Bit_Manipulation;

/** 24. Multiply two ints with shift-and-add; the exact product fits in long. */
public class P24 {
  public static long multiplyByShift(int first, int second) {
    boolean negative = (first < 0) != (second < 0);
    long multiplicand = Math.abs((long) first);
    long multiplier = Math.abs((long) second);
    long product = 0;
    while (multiplier != 0) {
      if ((multiplier & 1L) != 0) product += multiplicand;
      multiplicand <<= 1;
      multiplier >>>= 1;
    }
    return negative ? -product : product;
  }

  public static void main(String[] args) {
    System.out.println("-13 * 7 = " + multiplyByShift(-13, 7));
  }
}
