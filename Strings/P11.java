package Problem_Solving_Using_Java.Strings;

/** Multiplies non-negative decimal integers using grade-school multiplication. */
public class P11 {
  public static String multiplyStrings(String first, String second) {
    P10.validateNumber(first);
    P10.validateNumber(second);
    first = P10.normalize(first);
    second = P10.normalize(second);
    if (first.equals("0") || second.equals("0")) return "0";
    int[] digits = new int[first.length() + second.length()];
    for (int i = first.length() - 1; i >= 0; i--) {
      int carry = 0;
      for (int j = second.length() - 1; j >= 0; j--) {
        int position = i + j + 1;
        int value = digits[position] + (first.charAt(i) - '0') * (second.charAt(j) - '0') + carry;
        digits[position] = value % 10;
        carry = value / 10;
      }
      digits[i] += carry;
    }
    StringBuilder result = new StringBuilder();
    int index = 0;
    while (index < digits.length && digits[index] == 0) index++;
    for (; index < digits.length; index++) result.append(digits[index]);
    return result.toString();
  }

  public static void main(String[] args) {
    System.out.println("123456789 * 987654321 = " + multiplyStrings("123456789", "987654321"));
  }
}
