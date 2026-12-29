package Problem_Solving_Using_Java.Bit_Manipulation;

/** 5. Count set bits using Brian Kernighan's algorithm. */
public class P05 {
  public static int countSetBits(int value) {
    int count = 0;
    while (value != 0) {
      value &= value - 1;
      count++;
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println("Set bits in 29: " + countSetBits(29));
  }
}
