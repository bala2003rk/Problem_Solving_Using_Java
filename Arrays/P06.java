package Problem_Solving_Using_Java.Arrays;

public class P06 {
  public static int[] mergeSortedArrays(int[] first, int[] second) {
    if (first == null || second == null) {
      throw new IllegalArgumentException("Input arrays must not be null");
    }
    int[] merged = new int[first.length + second.length];
    int i = 0;
    int j = 0;
    int output = 0;
    while (i < first.length && j < second.length) {
      merged[output++] = first[i] <= second[j] ? first[i++] : second[j++];
    }
    while (i < first.length) {
      merged[output++] = first[i++];
    }
    while (j < second.length) {
      merged[output++] = second[j++];
    }
    return merged;
  }

  public static void main(String[] args) {
    int[] merged = mergeSortedArrays(new int[] {1, 3, 5}, new int[] {2, 4, 6});
    System.out.println("Merged array: " + java.util.Arrays.toString(merged));
  }
}
