package Problem_Solving_Using_Java.Strings;

/** Finds the prefix shared by every string in an array. */
public class P06 {
  public static String longestCommonPrefix(String[] words) {
    if (words == null || words.length == 0 || words[0] == null) return "";
    String prefix = words[0];
    for (int i = 1; i < words.length && !prefix.isEmpty(); i++) {
      if (words[i] == null) return "";
      while (!words[i].startsWith(prefix)) prefix = prefix.substring(0, prefix.length() - 1);
    }
    return prefix;
  }

  public static void main(String[] args) {
    System.out.println("Common prefix: " + longestCommonPrefix(new String[] {"flower", "flow", "flight"}));
  }
}
