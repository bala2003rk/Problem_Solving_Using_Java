package Problem_Solving_Using_Java.Arrays;

public class P16 {
  public static void nextPermutation(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) {
      pivot--;
    }
    if (pivot >= 0) {
      int successor = values.length - 1;
      while (values[successor] <= values[pivot]) {
        successor--;
      }
      swap(values, pivot, successor);
    }
    reverse(values, pivot + 1, values.length - 1);
  }

  private static void reverse(int[] values, int left, int right) {
    while (left < right) {
      swap(values, left++, right--);
    }
  }

  private static void swap(int[] values, int left, int right) {
    int temporary = values[left];
    values[left] = values[right];
    values[right] = temporary;
  }

  public static void main(String[] args) {
    int[] values = {1, 2, 3};
    nextPermutation(values);
    System.out.println("Next permutation: " + java.util.Arrays.toString(values));
  }
}
