package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.math.BigInteger;
import java.util.List;
import java.util.PriorityQueue;

/** Computes single-source shortest paths with nonnegative edge weights. */
public class P19 {
  public static final class Edge {
    public final int to;
    public final long weight;

    public Edge(int to, long weight) {
      this.to = to;
      this.weight = weight;
    }
  }

  private static final class State {
    final int vertex;
    final BigInteger distance;

    State(int vertex, BigInteger distance) {
      this.vertex = vertex;
      this.distance = distance;
    }
  }

  /**
   * Edges are directed; include reverse edges for an undirected graph.
   * Returns null for vertices unreachable from source.
   */
  public static BigInteger[] shortestPaths(List<List<Edge>> graph, int source) {
    if (graph == null || source < 0 || source >= graph.size())
      throw new IllegalArgumentException("Invalid graph or source");
    for (List<Edge> edges : graph) {
      if (edges == null) throw new IllegalArgumentException("Null adjacency list");
      for (Edge edge : edges)
        if (edge == null || edge.to < 0 || edge.to >= graph.size() || edge.weight < 0)
          throw new IllegalArgumentException("Invalid edge");
    }

    BigInteger[] distances = new BigInteger[graph.size()];
    distances[source] = BigInteger.ZERO;
    PriorityQueue<State> queue = new PriorityQueue<>((a, b) -> a.distance.compareTo(b.distance));
    queue.add(new State(source, BigInteger.ZERO));
    while (!queue.isEmpty()) {
      State state = queue.remove();
      if (!state.distance.equals(distances[state.vertex])) continue;
      for (Edge edge : graph.get(state.vertex)) {
        BigInteger candidate = state.distance.add(BigInteger.valueOf(edge.weight));
        if (distances[edge.to] == null || candidate.compareTo(distances[edge.to]) < 0) {
          distances[edge.to] = candidate;
          queue.add(new State(edge.to, candidate));
        }
      }
    }
    return distances;
  }

  public static void main(String[] args) {
    List<List<Edge>> graph = new ArrayList<>();
    for (int i = 0; i < 5; i++) graph.add(new ArrayList<Edge>());
    graph.get(0).add(new Edge(1, 4));
    graph.get(0).add(new Edge(2, 1));
    graph.get(2).add(new Edge(1, 2));
    graph.get(1).add(new Edge(3, 1));
    graph.get(2).add(new Edge(3, 5));
    graph.get(3).add(new Edge(4, 3));
    System.out.println("Distances from vertex 0: " + Arrays.toString(shortestPaths(graph, 0)));
  }
}
