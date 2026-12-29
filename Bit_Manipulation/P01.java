package Problem_Solving_Using_Java.Bit_Manipulation;

/** 1. Check whether an integer is even using its least-significant bit. */
public class P01 {
  public static boolean isEven(int value) {
    return (value & 1) == 0;
  }

  public static void main(String[] args) {
    System.out.println("13 is even: " + isEven(13));
    System.out.println("14 is even: " + isEven(14));
  }
}
