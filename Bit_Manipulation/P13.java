package Problem_Solving_Using_Java.Bit_Manipulation;

/** 13. Swap two integer values using XOR and return both swapped values. */
public class P13 {
  public static int[] swap(int first, int second) {
    if (first != second) {
      first ^= second;
      second ^= first;
      first ^= second;
    }
    return new int[] {first, second};
  }

  public static void main(String[] args) {
    int[] swapped = swap(12, 27);
    System.out.println("Swapped values: " + swapped[0] + ", " + swapped[1]);
  }
}
