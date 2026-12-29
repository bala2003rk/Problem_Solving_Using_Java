package Problem_Solving_Using_Java.Arrays;

public class P07 {
  /** Compacts a sorted array in place and returns the number of unique values. */
  public static int removeDuplicates(int[] sortedValues) {
    if (sortedValues == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    if (sortedValues.length == 0) {
      return 0;
    }
    int uniqueCount = 1;
    for (int i = 1; i < sortedValues.length; i++) {
      if (sortedValues[i] != sortedValues[uniqueCount - 1]) {
        sortedValues[uniqueCount++] = sortedValues[i];
      }
    }
    return uniqueCount;
  }

  public static void main(String[] args) {
    int[] values = {1, 1, 2, 2, 3};
    int uniqueCount = removeDuplicates(values);
    System.out.println("Unique prefix: "
        + java.util.Arrays.toString(java.util.Arrays.copyOf(values, uniqueCount)));
  }
}
