package Problem_Solving_Using_Java.Dynamic_Programming;

import java.math.BigInteger;

/** 18. Count distinct subsequences of source equal to target. */
public class P18 {
  public static BigInteger numDistinct(String source, String target) {
    if (source == null || target == null) throw new IllegalArgumentException("Strings must not be null");
    BigInteger[] ways = new BigInteger[target.length() + 1];
    java.util.Arrays.fill(ways, BigInteger.ZERO);
    ways[0] = BigInteger.ONE;
    for (int i = 0; i < source.length(); i++)
      for (int j = target.length(); j >= 1; j--)
        if (source.charAt(i) == target.charAt(j - 1)) ways[j] = ways[j].add(ways[j - 1]);
    return ways[target.length()];
  }

  public static void main(String[] args) {
    System.out.println("Distinct subsequences of \"rabbbit\" equal to \"rabbit\" = "
        + numDistinct("rabbbit", "rabbit"));
  }
}
