package Problem_Solving_Using_Java.Strings;

/** Generates the nth term of the count-and-say sequence, starting from "1". */
public class P20 {
  public static String countAndSay(int n) {
    if (n < 1) throw new IllegalArgumentException("n must be positive");
    String term = "1";
    for (int iteration = 1; iteration < n; iteration++) {
      StringBuilder next = new StringBuilder();
      for (int start = 0; start < term.length();) {
        int end = start + 1;
        while (end < term.length() && term.charAt(end) == term.charAt(start)) end++;
        next.append(end - start).append(term.charAt(start));
        start = end;
      }
      term = next.toString();
    }
    return term;
  }

  public static void main(String[] args) {
    System.out.println("Term 6: " + countAndSay(6));
  }
}
