package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
/** Computes a minimum spanning forest using Prim's algorithm. */
public class P21 {
  /** Undirected graph edge; include it in both endpoint adjacency lists. */
  public static final class Edge { public final int to; public final long weight; public Edge(int to,long weight){this.to=to;this.weight=weight;} }
  public static final class SelectedEdge { public final int from,to; public final long weight; private SelectedEdge(int f,int t,long w){from=f;to=t;weight=w;} public String toString(){return from+"-"+to+"("+weight+")";} }
  public static final class MSTResult { public final long totalWeight; public final List<SelectedEdge> edges; public final boolean connected; private MSTResult(long w,List<SelectedEdge> e,boolean c){totalWeight=w;edges=Collections.unmodifiableList(new ArrayList<>(e));connected=c;} }
  public static MSTResult minimumSpanningTree(List<List<Edge>> graph){if(graph==null)throw new IllegalArgumentException("Graph cannot be null");int n=graph.size();boolean[] seen=new boolean[n];List<SelectedEdge> chosen=new ArrayList<>();long total=0;PriorityQueue<SelectedEdge> q=new PriorityQueue<>((a,b)->{int c=Long.compare(a.weight,b.weight);if(c!=0)return c;c=Integer.compare(a.from,b.from);return c!=0?c:Integer.compare(a.to,b.to);});for(int root=0;root<n;root++){if(seen[root])continue;seen[root]=true;addEdges(graph,root,seen,q);while(!q.isEmpty()){SelectedEdge e=q.remove();if(seen[e.to])continue;seen[e.to]=true;chosen.add(e);total=Math.addExact(total,e.weight);addEdges(graph,e.to,seen,q);}}return new MSTResult(total,chosen,n==0||chosen.size()==n-1);}
  private static void addEdges(List<List<Edge>> g,int from,boolean[] seen,PriorityQueue<SelectedEdge> q){List<Edge> list=g.get(from);if(list==null)throw new IllegalArgumentException("Null adjacency list");for(Edge e:list){if(e==null||e.to<0||e.to>=g.size())throw new IllegalArgumentException("Invalid edge");if(!seen[e.to])q.add(new SelectedEdge(from,e.to,e.weight));}}
  private static void addUndirected(List<List<Edge>> g,int a,int b,long w){g.get(a).add(new Edge(b,w));g.get(b).add(new Edge(a,w));}
  public static void main(String[] args){List<List<Edge>> g=new ArrayList<>();for(int i=0;i<4;i++)g.add(new ArrayList<Edge>());addUndirected(g,0,1,10);addUndirected(g,0,2,6);addUndirected(g,0,3,5);addUndirected(g,1,3,15);addUndirected(g,2,3,4);MSTResult r=minimumSpanningTree(g);System.out.println("Prim MST edges: "+r.edges+", weight: "+r.totalWeight);}
}
