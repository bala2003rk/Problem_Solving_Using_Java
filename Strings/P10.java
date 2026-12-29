package Problem_Solving_Using_Java.Strings;

/** Adds non-negative decimal integers without converting them to numeric types. */
public class P10 {
  public static String addStrings(String first, String second) {
    validateNumber(first);
    validateNumber(second);
    int i = first.length() - 1, j = second.length() - 1, carry = 0;
    StringBuilder sum = new StringBuilder();
    while (i >= 0 || j >= 0 || carry > 0) {
      int value = carry;
      if (i >= 0) value += first.charAt(i--) - '0';
      if (j >= 0) value += second.charAt(j--) - '0';
      sum.append(value % 10);
      carry = value / 10;
    }
    return normalize(sum.reverse().toString());
  }

  static void validateNumber(String number) {
    if (number == null || number.isEmpty()) throw new IllegalArgumentException("Expected decimal digits");
    for (int i = 0; i < number.length(); i++) {
      if (number.charAt(i) < '0' || number.charAt(i) > '9') {
        throw new IllegalArgumentException("Expected decimal digits");
      }
    }
  }

  static String normalize(String number) {
    int index = 0;
    while (index < number.length() - 1 && number.charAt(index) == '0') index++;
    return number.substring(index);
  }

  public static void main(String[] args) {
    System.out.println("12345678901234567890 + 9876543210 = "
        + addStrings("12345678901234567890", "9876543210"));
  }
}
