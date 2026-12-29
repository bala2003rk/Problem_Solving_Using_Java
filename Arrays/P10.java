package Problem_Solving_Using_Java.Arrays;

public class P10 {
  public static long[] productExceptSelf(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    long[] products = new long[values.length];
    long prefix = 1;
    for (int i = 0; i < values.length; i++) {
      products[i] = prefix;
      prefix *= values[i];
    }
    long suffix = 1;
    for (int i = values.length - 1; i >= 0; i--) {
      products[i] *= suffix;
      suffix *= values[i];
    }
    return products;
  }

  public static void main(String[] args) {
    System.out.println("Products: " + java.util.Arrays.toString(
        productExceptSelf(new int[] {1, 2, 3, 4})));
  }
}
