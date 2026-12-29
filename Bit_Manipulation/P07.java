package Problem_Solving_Using_Java.Bit_Manipulation;

/** 7. Find the value occurring once when every other value occurs twice. */
public class P07 {
  public static int findSingleNumber(int[] values) {
    int result = 0;
    for (int value : values) {
      result ^= value;
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println("Single value: " + findSingleNumber(new int[] {4, 1, 2, 1, 2}));
  }
}
