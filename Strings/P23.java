package Problem_Solving_Using_Java.Strings;

/** Checks whether characters in two strings have a consistent bijective mapping. */
public class P23 {
  public static boolean isIsomorphic(String first, String second) {
    if (first == null || second == null || first.length() != second.length()) return false;
    int[] forward = new int[Character.MAX_VALUE + 1];
    int[] reverse = new int[Character.MAX_VALUE + 1];
    for (int i = 0; i < first.length(); i++) {
      char left = first.charAt(i), right = second.charAt(i);
      if (forward[left] != reverse[right]) return false;
      forward[left] = reverse[right] = i + 1;
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println("egg / add: " + isIsomorphic("egg", "add"));
  }
}
