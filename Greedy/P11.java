package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/** Merges overlapping intervals in ascending order. */
public class P11 {
  public static int[][] mergeIntervals(int[][] intervals) { if (intervals == null) throw new IllegalArgumentException("Intervals cannot be null"); int[][] sorted = new int[intervals.length][2]; for (int i=0;i<intervals.length;i++){if(intervals[i]==null||intervals[i].length<2||intervals[i][1]<intervals[i][0])throw new IllegalArgumentException("Invalid interval");sorted[i]=new int[]{intervals[i][0],intervals[i][1]};}Arrays.sort(sorted,(a,b)->{int c=Integer.compare(a[0],b[0]);return c!=0?c:Integer.compare(a[1],b[1]);});List<int[]> out=new ArrayList<>();for(int[] x:sorted){if(out.isEmpty()||x[0]>out.get(out.size()-1)[1])out.add(x);else out.get(out.size()-1)[1]=Math.max(out.get(out.size()-1)[1],x[1]);}return out.toArray(new int[out.size()][]); }
  public static void main(String[] args){System.out.println("Merged intervals: "+Arrays.deepToString(mergeIntervals(new int[][]{{1,3},{2,6},{8,10},{15,18}})));}
}
