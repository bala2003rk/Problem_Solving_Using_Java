package Problem_Solving_Using_Java.Sorting_Searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Returns up to k most frequent values; ties are ordered by larger value first. */
public class P16 {
  private static final class Entry {
    final int value;
    final int frequency;

    Entry(int value, int frequency) {
      this.value = value;
      this.frequency = frequency;
    }
  }

  public static int[] topKFrequent(int[] values, int k) {
    if (k < 0) {
      throw new IllegalArgumentException("k cannot be negative");
    }
    Map<Integer, Integer> frequencies = new HashMap<>();
    for (int value : values) {
      frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
    }
    PriorityQueue<Entry> best = new PriorityQueue<>((a, b) -> {
      int byFrequency = Integer.compare(a.frequency, b.frequency);
      return byFrequency != 0 ? byFrequency : Integer.compare(a.value, b.value);
    });
    for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
      best.offer(new Entry(entry.getKey(), entry.getValue()));
      if (best.size() > k) {
        best.poll();
      }
    }
    List<Entry> ordered = new ArrayList<>(best);
    ordered.sort((a, b) -> {
      int byFrequency = Integer.compare(b.frequency, a.frequency);
      return byFrequency != 0 ? byFrequency : Integer.compare(b.value, a.value);
    });
    int[] result = new int[ordered.size()];
    for (int i = 0; i < ordered.size(); i++) {
      result[i] = ordered.get(i).value;
    }
    return result;
  }

  public static void main(String[] args) {
    int[] values = {1, 1, 1, 2, 2, 3};
    System.out.println("Top 2 frequent in " + Arrays.toString(values) + ": "
        + Arrays.toString(topKFrequent(values, 2)));
  }
}
