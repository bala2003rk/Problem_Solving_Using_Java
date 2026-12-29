package Problem_Solving_Using_Java.Arrays;

public class P22 {
  public static int search(int[] rotatedSortedValues, int target) {
    if (rotatedSortedValues == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    int left = 0;
    int right = rotatedSortedValues.length - 1;
    while (left <= right) {
      int middle = left + (right - left) / 2;
      if (rotatedSortedValues[middle] == target) {
        return middle;
      }
      if (rotatedSortedValues[left] <= rotatedSortedValues[middle]) {
        if (rotatedSortedValues[left] <= target && target < rotatedSortedValues[middle]) {
          right = middle - 1;
        } else {
          left = middle + 1;
        }
      } else if (rotatedSortedValues[middle] < target
          && target <= rotatedSortedValues[right]) {
        left = middle + 1;
      } else {
        right = middle - 1;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    System.out.println("Index of 0: " + search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
  }
}
