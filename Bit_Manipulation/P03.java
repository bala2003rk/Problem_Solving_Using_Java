package Problem_Solving_Using_Java.Bit_Manipulation;

/** 3. Clear the zero-based k-th bit of an integer. */
public class P03 {
  public static int clearKthBit(int value, int k) {
    checkBitIndex(k);
    return value & ~(1 << k);
  }

  private static void checkBitIndex(int k) {
    if (k < 0 || k >= Integer.SIZE) {
      throw new IllegalArgumentException("Bit index must be between 0 and 31");
    }
  }

  public static void main(String[] args) {
    System.out.println("Clear bit 2 in 15: " + clearKthBit(15, 2));
  }
}
