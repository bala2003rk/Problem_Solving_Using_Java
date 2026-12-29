package Problem_Solving_Using_Java.Bit_Manipulation;

/** 2. Set the zero-based k-th bit of an integer. */
public class P02 {
  public static int setKthBit(int value, int k) {
    checkBitIndex(k);
    return value | (1 << k);
  }

  private static void checkBitIndex(int k) {
    if (k < 0 || k >= Integer.SIZE) {
      throw new IllegalArgumentException("Bit index must be between 0 and 31");
    }
  }

  public static void main(String[] args) {
    System.out.println("Set bit 1 in 8: " + setKthBit(8, 1));
  }
}
