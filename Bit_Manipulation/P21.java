package Problem_Solving_Using_Java.Bit_Manipulation;

/** 21. Compute XOR of all integers from zero through n in constant time. */
public class P21 {
  public static int xorZeroToN(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be non-negative");
    switch (n & 3) {
      case 0: return n;
      case 1: return 1;
      case 2: return n + 1;
      default: return 0;
    }
  }

  public static void main(String[] args) {
    System.out.println("XOR from 0 through 10: " + xorZeroToN(10));
  }
}
