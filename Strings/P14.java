package Problem_Solving_Using_Java.Strings;

/** Converts Roman numeral symbols to an integer using subtractive pairs. */
public class P14 {
  public static int romanToInt(String roman) {
    if (roman == null) throw new IllegalArgumentException("Roman numeral cannot be null");
    int total = 0;
    for (int i = 0; i < roman.length(); i++) {
      int value = valueOf(roman.charAt(i));
      if (i + 1 < roman.length() && value < valueOf(roman.charAt(i + 1))) total -= value;
      else total += value;
    }
    return total;
  }

  private static int valueOf(char symbol) {
    switch (symbol) {
      case 'I': return 1;
      case 'V': return 5;
      case 'X': return 10;
      case 'L': return 50;
      case 'C': return 100;
      case 'D': return 500;
      case 'M': return 1000;
      default: throw new IllegalArgumentException("Invalid Roman numeral symbol: " + symbol);
    }
  }

  public static void main(String[] args) {
    System.out.println("MCMXCIV = " + romanToInt("MCMXCIV"));
  }
}
