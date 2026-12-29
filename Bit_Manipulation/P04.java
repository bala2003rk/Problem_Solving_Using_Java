package Problem_Solving_Using_Java.Bit_Manipulation;

/** 4. Toggle the zero-based k-th bit of an integer. */
public class P04 {
  public static int toggleKthBit(int value, int k) {
    checkBitIndex(k);
    return value ^ (1 << k);
  }

  private static void checkBitIndex(int k) {
    if (k < 0 || k >= Integer.SIZE) {
      throw new IllegalArgumentException("Bit index must be between 0 and 31");
    }
  }

  public static void main(String[] args) {
    System.out.println("Toggle bit 1 in 10: " + toggleKthBit(10, 1));
  }
}
