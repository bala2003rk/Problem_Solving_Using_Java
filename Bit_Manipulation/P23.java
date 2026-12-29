package Problem_Solving_Using_Java.Bit_Manipulation;

/** 23. Add integers using XOR for sum bits and carry propagation. */
public class P23 {
  public static int addWithoutPlus(int first, int second) {
    while (second != 0) {
      int carry = (first & second) << 1;
      first ^= second;
      second = carry;
    }
    return first;
  }

  public static void main(String[] args) {
    System.out.println("19 + 23 = " + addWithoutPlus(19, 23));
  }
}
