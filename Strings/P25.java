package Problem_Solving_Using_Java.Strings;

/** Checks whether one string is a rotation of another. */
public class P25 {
  public static boolean isRotation(String original, String candidate) {
    return original != null && candidate != null && original.length() == candidate.length()
        && (original + original).contains(candidate);
  }

  public static void main(String[] args) {
    System.out.println("waterbottle / erbottlewat: " + isRotation("waterbottle", "erbottlewat"));
  }
}
