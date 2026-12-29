package Problem_Solving_Using_Java.Bit_Manipulation;

/** 9. Find the missing value from the distinct range 0 through n. */
public class P09 {
  public static int findMissingNumber(int[] values) {
    int missing = values.length;
    for (int i = 0; i < values.length; i++) {
      missing ^= i ^ values[i];
    }
    return missing;
  }

  public static void main(String[] args) {
    System.out.println("Missing number: " + findMissingNumber(new int[] {3, 0, 1}));
  }
}
