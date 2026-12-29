package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
/** Computes single-source shortest paths with nonnegative edge weights. */
public class P19 {
  public static final long UNREACHABLE=Long.MAX_VALUE;
  public static final class Edge { public final int to; public final long weight; public Edge(int to,long weight){this.to=to;this.weight=weight;} }
  private static final class State { final int vertex; final long distance; State(int v,long d){vertex=v;distance=d;} }
  /** Edges are directed; include reverse edges for an undirected graph. */
  public static long[] shortestPaths(List<List<Edge>> graph,int source){if(graph==null||source<0||source>=graph.size())throw new IllegalArgumentException("Invalid graph or source");for(List<Edge> list:graph){if(list==null)throw new IllegalArgumentException("Null adjacency list");for(Edge e:list)if(e==null||e.to<0||e.to>=graph.size()||e.weight<0)throw new IllegalArgumentException("Invalid edge");}long[] d=new long[graph.size()];Arrays.fill(d,UNREACHABLE);d[source]=0;PriorityQueue<State> q=new PriorityQueue<>((a,b)->Long.compare(a.distance,b.distance));q.add(new State(source,0));while(!q.isEmpty()){State s=q.remove();if(s.distance!=d[s.vertex])continue;for(Edge e:graph.get(s.vertex))if(s.distance<=Long.MAX_VALUE-e.weight){long nd=s.distance+e.weight;if(nd<d[e.to]){d[e.to]=nd;q.add(new State(e.to,nd));}}}return d;}
  public static void main(String[] args){List<List<Edge>> g=new ArrayList<>();for(int i=0;i<5;i++)g.add(new ArrayList<Edge>());g.get(0).add(new Edge(1,4));g.get(0).add(new Edge(2,1));g.get(2).add(new Edge(1,2));g.get(1).add(new Edge(3,1));g.get(2).add(new Edge(3,5));g.get(3).add(new Edge(4,3));System.out.println("Distances from vertex 0: "+Arrays.toString(shortestPaths(g,0)));}
}
