package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;

/** Reconstructs a queue from [height, taller-or-equal people before] pairs. */
public class P17 {
  public static int[][] reconstructQueue(int[][] people) {
    if (people == null) throw new IllegalArgumentException("People cannot be null");
    int[][] sorted = new int[people.length][2];
    for (int i = 0; i < people.length; i++) {
      if (people[i] == null || people[i].length < 2 || people[i][1] < 0)
        throw new IllegalArgumentException("Invalid person entry");
      sorted[i] = new int[] {people[i][0], people[i][1]};
    }
    Arrays.sort(sorted, (a, b) -> {
      int byHeight = Integer.compare(a[0], b[0]);
      return byHeight != 0 ? byHeight : Integer.compare(b[1], a[1]);
    });

    int size = sorted.length;
    int remaining = size;
    int[] tree = new int[size + 1];
    for (int i = 1; i <= size; i++) tree[i] = i & -i;
    int[][] queue = new int[size][];
    for (int[] person : sorted) {
      int order = person[1] + 1;
      if (order > remaining) throw new IllegalArgumentException("Inconsistent queue constraints");
      int position = selectEmptySlot(tree, size, order);
      queue[position - 1] = person;
      for (int i = position; i <= size; i += i & -i) tree[i]--;
      remaining--;
    }
    return queue;
  }

  private static int selectEmptySlot(int[] tree, int size, int order) {
    int index = 0;
    for (int step = Integer.highestOneBit(size); step != 0; step >>= 1) {
      int next = index + step;
      if (next <= size && tree[next] < order) {
        index = next;
        order -= tree[next];
      }
    }
    return index + 1;
  }

  public static void main(String[] args) {
    System.out.println("Reconstructed queue: " + Arrays.deepToString(
        reconstructQueue(new int[][] {{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}})));
  }
}
