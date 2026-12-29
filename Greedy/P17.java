package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Reconstructs a queue from [height, taller-or-equal people before] pairs. */
public class P17 {
  public static int[][] reconstructQueue(int[][] people){if(people==null)throw new IllegalArgumentException("People cannot be null");int[][] a=new int[people.length][2];for(int i=0;i<a.length;i++){if(people[i]==null||people[i].length<2||people[i][1]<0)throw new IllegalArgumentException("Invalid person entry");a[i]=new int[]{people[i][0],people[i][1]};}Arrays.sort(a,(x,y)->{int c=Integer.compare(y[0],x[0]);return c!=0?c:Integer.compare(x[1],y[1]);});int[][] q=new int[a.length][];int size=0;for(int[] p:a){if(p[1]>size)throw new IllegalArgumentException("Inconsistent queue constraints");System.arraycopy(q,p[1],q,p[1]+1,size-p[1]);q[p[1]]=p;size++;}return q;}
  public static void main(String[] args){System.out.println("Reconstructed queue: "+Arrays.deepToString(reconstructQueue(new int[][]{{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}})));}
}
