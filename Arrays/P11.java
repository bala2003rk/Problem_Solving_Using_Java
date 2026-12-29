package Problem_Solving_Using_Java.Arrays;

public class P11 {
  public static long trappedWater(int[] heights) {
    if (heights == null) {
      throw new IllegalArgumentException("Heights must not be null");
    }
    int left = 0;
    int right = heights.length - 1;
    int leftMaximum = 0;
    int rightMaximum = 0;
    long water = 0;
    while (left < right) {
      if (heights[left] <= heights[right]) {
        leftMaximum = Math.max(leftMaximum, heights[left]);
        water += leftMaximum - heights[left++];
      } else {
        rightMaximum = Math.max(rightMaximum, heights[right]);
        water += rightMaximum - heights[right--];
      }
    }
    return water;
  }

  public static void main(String[] args) {
    System.out.println("Trapped water: "
        + trappedWater(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
  }
}
