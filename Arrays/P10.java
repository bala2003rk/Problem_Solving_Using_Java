package Problem_Solving_Using_Java.Arrays;

import java.math.BigInteger;

public class P10 {
  public static BigInteger[] productExceptSelf(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values must not be null");
    }
    BigInteger[] products = new BigInteger[values.length];
    BigInteger prefix = BigInteger.ONE;
    for (int i = 0; i < values.length; i++) {
      products[i] = prefix;
      prefix = prefix.multiply(BigInteger.valueOf(values[i]));
    }
    BigInteger suffix = BigInteger.ONE;
    for (int i = values.length - 1; i >= 0; i--) {
      products[i] = products[i].multiply(suffix);
      suffix = suffix.multiply(BigInteger.valueOf(values[i]));
    }
    return products;
  }

  public static void main(String[] args) {
    System.out.println("Products: " + java.util.Arrays.toString(
        productExceptSelf(new int[] {1, 2, 3, 4})));
  }
}
