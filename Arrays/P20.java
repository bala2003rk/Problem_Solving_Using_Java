package Problem_Solving_Using_Java.Arrays;

public class P20 {
  /** Finds the absent value from the range 0 through values.length. */
  public static int missingNumber(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int missing = values.length;
    for (int i = 0; i < values.length; i++) {
      missing ^= i ^ values[i];
    }
    return missing;
  }

  public static void main(String[] args) {
    System.out.println("Missing number: " + missingNumber(new int[] {3, 0, 1}));
  }
}
