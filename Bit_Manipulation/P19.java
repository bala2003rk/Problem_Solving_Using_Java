package Problem_Solving_Using_Java.Bit_Manipulation;

/** 19. Compute the bitwise AND of every integer in [left, right]. */
public class P19 {
  public static int andRange(int left, int right) {
    if (left < 0 || right < left) {
      throw new IllegalArgumentException("Require 0 <= left <= right");
    }
    int shifts = 0;
    while (left != right) {
      left >>>= 1;
      right >>>= 1;
      shifts++;
    }
    return left << shifts;
  }

  public static void main(String[] args) {
    System.out.println("AND of [5, 7]: " + andRange(5, 7));
  }
}
