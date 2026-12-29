package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/** Computes a minimum spanning forest using Kruskal's algorithm. */
public class P20 {
  public static final class Edge { public final int from,to; public final long weight; public Edge(int from,int to,long weight){this.from=from;this.to=to;this.weight=weight;} public String toString(){return from+"-"+to+"("+weight+")";} }
  public static final class MSTResult { public final long totalWeight; public final List<Edge> edges; public final boolean connected; private MSTResult(long w,List<Edge> e,boolean c){totalWeight=w;edges=Collections.unmodifiableList(new ArrayList<>(e));connected=c;} }
  /** Treats edges as undirected; disconnected input returns a minimum spanning forest. */
  public static MSTResult minimumSpanningTree(int vertices,List<Edge> edges){if(vertices<0||edges==null)throw new IllegalArgumentException("Invalid graph");List<Edge> sorted=new ArrayList<>(edges);for(Edge e:sorted)if(e==null||e.from<0||e.from>=vertices||e.to<0||e.to>=vertices)throw new IllegalArgumentException("Invalid edge endpoint");sorted.sort(Comparator.comparingLong((Edge e)->e.weight).thenComparingInt(e->Math.min(e.from,e.to)).thenComparingInt(e->Math.max(e.from,e.to)));int[] parent=new int[vertices],rank=new int[vertices];for(int i=0;i<vertices;i++)parent[i]=i;List<Edge> chosen=new ArrayList<>();long total=0;for(Edge e:sorted){int a=find(parent,e.from),b=find(parent,e.to);if(a!=b){if(rank[a]<rank[b])parent[a]=b;else if(rank[a]>rank[b])parent[b]=a;else{parent[b]=a;rank[a]++;}chosen.add(e);total=Math.addExact(total,e.weight);if(chosen.size()==vertices-1)break;}}return new MSTResult(total,chosen,vertices==0||chosen.size()==vertices-1);}
  private static int find(int[] p,int v){if(p[v]!=v)p[v]=find(p,p[v]);return p[v];}
  public static void main(String[] args){List<Edge> e=new ArrayList<>();e.add(new Edge(0,1,10));e.add(new Edge(0,2,6));e.add(new Edge(0,3,5));e.add(new Edge(1,3,15));e.add(new Edge(2,3,4));MSTResult r=minimumSpanningTree(4,e);System.out.println("Kruskal MST edges: "+r.edges+", weight: "+r.totalWeight);}
}
