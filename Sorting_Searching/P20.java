package Problem_Solving_Using_Java.Sorting_Searching;

/** Minimum possible maximum pages assigned contiguously; returns -1 if impossible. */
public class P20 {
  public static long allocateMinimumPages(int[] pages, int students) {
    if (students <= 0 || pages.length == 0 || students > pages.length) {
      return -1;
    }
    long low = 0;
    long high = 0;
    for (int count : pages) {
      if (count < 0) {
        throw new IllegalArgumentException("Page counts cannot be negative");
      }
      low = Math.max(low, count);
      high += count;
    }
    while (low < high) {
      long limit = low + (high - low) / 2;
      if (requiredStudents(pages, limit) <= students) {
        high = limit;
      } else {
        low = limit + 1;
      }
    }
    return low;
  }

  private static int requiredStudents(int[] pages, long limit) {
    int students = 1;
    long assigned = 0;
    for (int count : pages) {
      if (assigned + count > limit) {
        students++;
        assigned = count;
      } else {
        assigned += count;
      }
    }
    return students;
  }

  public static void main(String[] args) {
    int[] pages = {12, 34, 67, 90};
    System.out.println("Minimum pages for 2 students: " + allocateMinimumPages(pages, 2));
  }
}
