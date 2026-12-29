package Problem_Solving_Using_Java.Arrays;

public class P09 {
  /** Rotates the array to the right; negative distances rotate it to the left. */
  public static void rotate(int[] values, int distance) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    if (values.length < 2) {
      return;
    }
    int rotations = Math.floorMod(distance, values.length);
    reverse(values, 0, values.length - 1);
    reverse(values, 0, rotations - 1);
    reverse(values, rotations, values.length - 1);
  }

  private static void reverse(int[] values, int left, int right) {
    while (left < right) {
      int temporary = values[left];
      values[left++] = values[right];
      values[right--] = temporary;
    }
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 3, 4, 5, 6, 7};
    rotate(values, 3);
    System.out.println("Rotated array: " + java.util.Arrays.toString(values));
  }
}
