package Problem_Solving_Using_Java.Strings;

import java.util.Arrays;

/** Computes the Z-array: prefix-match lengths starting at each string position. */
public class P19 {
  public static int[] zArray(String text) {
    if (text == null) return new int[0];
    int[] z = new int[text.length()];
    int left = 0, right = 0;
    for (int i = 1; i < text.length(); i++) {
      if (i <= right) z[i] = Math.min(right - i + 1, z[i - left]);
      while (i + z[i] < text.length() && text.charAt(z[i]) == text.charAt(i + z[i])) z[i]++;
      if (i + z[i] - 1 > right) {
        left = i;
        right = i + z[i] - 1;
      }
    }
    return z;
  }

  public static void main(String[] args) {
    System.out.println(Arrays.toString(zArray("aabcaabxaaaz")));
  }
}
