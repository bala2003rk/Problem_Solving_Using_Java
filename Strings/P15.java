package Problem_Solving_Using_Java.Strings;

/** Converts an integer from 1 through 3999 into a canonical Roman numeral. */
public class P15 {
  public static String intToRoman(int number) {
    if (number < 1 || number > 3999) throw new IllegalArgumentException("Expected 1 through 3999");
    int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    StringBuilder roman = new StringBuilder();
    for (int i = 0; i < values.length; i++) {
      while (number >= values[i]) {
        roman.append(symbols[i]);
        number -= values[i];
      }
    }
    return roman.toString();
  }

  public static void main(String[] args) {
    System.out.println("1994 = " + intToRoman(1994));
  }
}
