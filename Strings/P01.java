package Problem_Solving_Using_Java.Strings;

/** Checks whether text is a palindrome, ignoring punctuation and case. */
public class P01 {
  public static boolean isPalindrome(String text) {
    if (text == null) return false;
    int left = 0, right = text.length() - 1;
    while (left < right) {
      while (left < right && !Character.isLetterOrDigit(text.charAt(left))) left++;
      while (left < right && !Character.isLetterOrDigit(text.charAt(right))) right--;
      if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) return false;
      left++;
      right--;
    }
    return true;
  }

  public static void main(String[] args) {
    String sample = "A man, a plan, a canal: Panama!";
    System.out.println("\"" + sample + "\" is palindrome: " + isPalindrome(sample));
  }
}
