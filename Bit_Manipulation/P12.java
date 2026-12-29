package Problem_Solving_Using_Java.Bit_Manipulation;

/** 12. Reverse all 32 bits of an integer. */
public class P12 {
  public static int reverseBits(int value) {
    value = ((value >>> 1) & 0x55555555) | ((value & 0x55555555) << 1);
    value = ((value >>> 2) & 0x33333333) | ((value & 0x33333333) << 2);
    value = ((value >>> 4) & 0x0f0f0f0f) | ((value & 0x0f0f0f0f) << 4);
    value = ((value >>> 8) & 0x00ff00ff) | ((value & 0x00ff00ff) << 8);
    return (value >>> 16) | (value << 16);
  }

  public static void main(String[] args) {
    int value = 13;
    int reversed = reverseBits(value);
    System.out.println("Bits of " + value + ": " + Integer.toBinaryString(value));
    System.out.println("Reversed bits: " + Integer.toBinaryString(reversed));
  }
}
