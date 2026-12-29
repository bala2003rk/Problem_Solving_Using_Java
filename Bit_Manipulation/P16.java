package Problem_Solving_Using_Java.Bit_Manipulation;

/** 16. Count trailing zero bits in a 32-bit integer (32 for zero). */
public class P16 {
  public static int trailingZeroCount(int value) {
    if (value == 0) return Integer.SIZE;
    int count = 0;
    while ((value & 1) == 0) {
      value >>>= 1;
      count++;
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println("Trailing zeros in 40: " + trailingZeroCount(40));
  }
}
