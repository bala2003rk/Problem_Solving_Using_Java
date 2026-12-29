package Problem_Solving_Using_Java.Arrays;

import java.util.ArrayDeque;
import java.util.Deque;

public class P12 {
  public static int[] slidingWindowMaximum(int[] values, int windowSize) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    if (windowSize <= 0 || windowSize > values.length) {
      throw new IllegalArgumentException("Window size must be between 1 and array length");
    }
    int[] maxima = new int[values.length - windowSize + 1];
    Deque<Integer> candidates = new ArrayDeque<>();
    for (int i = 0; i < values.length; i++) {
      while (!candidates.isEmpty() && candidates.peekFirst() <= i - windowSize) {
        candidates.removeFirst();
      }
      while (!candidates.isEmpty() && values[candidates.peekLast()] <= values[i]) {
        candidates.removeLast();
      }
      candidates.addLast(i);
      if (i >= windowSize - 1) {
        maxima[i - windowSize + 1] = values[candidates.peekFirst()];
      }
    }
    return maxima;
  }

  public static void main(String[] args) {
    System.out.println("Window maxima: " + java.util.Arrays.toString(
        slidingWindowMaximum(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)));
  }
}
