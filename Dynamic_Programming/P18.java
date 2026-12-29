package Problem_Solving_Using_Java.Dynamic_Programming;

/** 18. Count distinct subsequences of source equal to target. */
public class P18 {
  public static long numDistinct(String source, String target) {
    if (source == null || target == null) throw new IllegalArgumentException("Strings must not be null");
    long[] ways = new long[target.length() + 1];
    ways[0] = 1;
    for (int i = 0; i < source.length(); i++)
      for (int j = target.length(); j >= 1; j--)
        if (source.charAt(i) == target.charAt(j - 1)) ways[j] += ways[j - 1];
    return ways[target.length()];
  }

  public static void main(String[] args) {
    System.out.println("Distinct subsequences of \"rabbbit\" equal to \"rabbit\" = "
        + numDistinct("rabbbit", "rabbit"));
  }
}
