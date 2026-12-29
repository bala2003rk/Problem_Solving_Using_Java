package Problem_Solving_Using_Java.Recursion_Backtracking;

import java.util.Arrays;

/**
 * 22. M Coloring
 *
 * Colors an undirected graph using at most m colors, or returns null if impossible.
 * Time: O(m^V); recursion space: O(V).
 */
public class P22 {
  public static int[] colorGraph(int[][] graph, int colorCount) {
    if (graph == null || colorCount < 0) {
      throw new IllegalArgumentException("graph cannot be null and color count must be non-negative");
    }
    int vertices = graph.length;
    for (int row = 0; row < vertices; row++) {
      if (graph[row] == null || graph[row].length != vertices) {
        throw new IllegalArgumentException("graph must be a square adjacency matrix");
      }
      for (int column = 0; column < vertices; column++) {
        if (graph[row][column] != 0 && graph[row][column] != 1) {
          throw new IllegalArgumentException("graph must be a 0/1 adjacency matrix");
        }
      }
      if (graph[row][row] != 0) throw new IllegalArgumentException("graph cannot contain self-loops");
    }
    for (int row = 0; row < vertices; row++) {
      for (int column = 0; column < vertices; column++) {
        if (graph[row][column] != graph[column][row]) {
          throw new IllegalArgumentException("graph must be symmetric");
        }
      }
    }
    int[] colors = new int[vertices];
    if (assignColor(graph, colorCount, 0, colors)) return colors;
    return null;
  }

  private static boolean assignColor(int[][] graph, int colorCount, int vertex, int[] colors) {
    if (vertex == graph.length) return true;
    for (int color = 1; color <= colorCount; color++) {
      boolean available = true;
      for (int neighbor = 0; neighbor < graph.length; neighbor++) {
        if (graph[vertex][neighbor] == 1 && colors[neighbor] == color) {
          available = false;
          break;
        }
      }
      if (available) {
        colors[vertex] = color;
        if (assignColor(graph, colorCount, vertex + 1, colors)) return true;
        colors[vertex] = 0;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int[][] graph = {{0, 1, 1}, {1, 0, 1}, {1, 1, 0}};
    System.out.println("Colors: " + Arrays.toString(colorGraph(graph, 3)));
  }
}
