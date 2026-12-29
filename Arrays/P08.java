package Problem_Solving_Using_Java.Arrays;

public class P08 {
  public static void moveZeroes(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int nextNonZero = 0;
    for (int value : values) {
      if (value != 0) {
        values[nextNonZero++] = value;
      }
    }
    while (nextNonZero < values.length) {
      values[nextNonZero++] = 0;
    }
  }

  public static void main(String[] args) {
    int[] values = {0, 1, 0, 3, 12};
    moveZeroes(values);
    System.out.println("After moving zeroes: " + java.util.Arrays.toString(values));
  }
}
