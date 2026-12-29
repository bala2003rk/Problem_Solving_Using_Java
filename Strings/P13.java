package Problem_Solving_Using_Java.Strings;

/** Arranges characters in a zigzag and reads the rows in order. */
public class P13 {
  public static String convert(String text, int rows) {
    if (text == null) return "";
    if (rows <= 1 || rows >= text.length()) return text;
    StringBuilder[] resultRows = new StringBuilder[rows];
    for (int i = 0; i < rows; i++) resultRows[i] = new StringBuilder();
    int row = 0, direction = 1;
    for (int i = 0; i < text.length(); i++) {
      resultRows[row].append(text.charAt(i));
      if (row == 0) direction = 1;
      else if (row == rows - 1) direction = -1;
      row += direction;
    }
    StringBuilder result = new StringBuilder();
    for (StringBuilder resultRow : resultRows) result.append(resultRow);
    return result.toString();
  }

  public static void main(String[] args) {
    System.out.println("Zigzag: " + convert("PAYPALISHIRING", 3));
  }
}
