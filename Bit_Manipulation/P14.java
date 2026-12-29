package Problem_Solving_Using_Java.Bit_Manipulation;

/** 14. Isolate the rightmost set bit, or return zero if none is set. */
public class P14 {
  public static int rightmostSetBit(int value) {
    return value & -value;
  }

  public static void main(String[] args) {
    System.out.println("Rightmost set bit of 40: " + rightmostSetBit(40));
  }
}
