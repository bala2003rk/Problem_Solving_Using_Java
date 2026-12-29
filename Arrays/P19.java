package Problem_Solving_Using_Java.Arrays;

import java.util.OptionalInt;

public class P19 {
  public static OptionalInt majorityElement(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int candidate = 0;
    int balance = 0;
    for (int value : values) {
      if (balance == 0) {
        candidate = value;
      }
      balance += value == candidate ? 1 : -1;
    }
    int occurrences = 0;
    for (int value : values) {
      if (value == candidate) {
        occurrences++;
      }
    }
    return occurrences > values.length / 2 ? OptionalInt.of(candidate) : OptionalInt.empty();
  }

  public static void main(String[] args) {
    System.out.println("Majority element: " + majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
  }
}
