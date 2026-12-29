package Problem_Solving_Using_Java.Bit_Manipulation;

/** 6. Test whether a positive integer is a power of two. */
public class P06 {
  public static boolean isPowerOfTwo(int value) {
    return value > 0 && (value & (value - 1)) == 0;
  }

  public static void main(String[] args) {
    System.out.println("32 is a power of two: " + isPowerOfTwo(32));
  }
}
