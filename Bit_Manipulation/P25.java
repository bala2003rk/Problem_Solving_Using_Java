package Problem_Solving_Using_Java.Bit_Manipulation;

/** 25. Divide ints by repeatedly subtracting the largest shifted divisor. */
public class P25 {
  public static int divideByShift(int dividend, int divisor) {
    if (divisor == 0) throw new ArithmeticException("Division by zero");
    if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
    boolean negative = (dividend < 0) != (divisor < 0);
    long remainder = Math.abs((long) dividend);
    long positiveDivisor = Math.abs((long) divisor);
    long quotient = 0;
    while (remainder >= positiveDivisor) {
      int shift = 0;
      while (shift < 31 && (positiveDivisor << (shift + 1)) <= remainder) shift++;
      remainder -= positiveDivisor << shift;
      quotient |= 1L << shift;
    }
    return (int) (negative ? -quotient : quotient);
  }

  public static void main(String[] args) {
    System.out.println("-100 / 9 = " + divideByShift(-100, 9));
  }
}
