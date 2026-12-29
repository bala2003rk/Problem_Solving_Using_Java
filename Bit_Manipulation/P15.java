package Problem_Solving_Using_Java.Bit_Manipulation;

/** 15. Count leading zero bits in a 32-bit integer. */
public class P15 {
  public static int leadingZeroCount(int value) {
    if (value == 0) return Integer.SIZE;
    int count = 0;
    if ((value & 0xffff0000) == 0) { count += 16; value <<= 16; }
    if ((value & 0xff000000) == 0) { count += 8; value <<= 8; }
    if ((value & 0xf0000000) == 0) { count += 4; value <<= 4; }
    if ((value & 0xc0000000) == 0) { count += 2; value <<= 2; }
    if ((value & 0x80000000) == 0) count++;
    return count;
  }

  public static void main(String[] args) {
    System.out.println("Leading zeros in 16: " + leadingZeroCount(16));
  }
}
