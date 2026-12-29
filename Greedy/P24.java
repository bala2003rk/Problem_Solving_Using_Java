package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
import java.util.PriorityQueue;
/** Computes the number of rooms needed to host all meetings. */
public class P24 {
  public static int minimumRooms(int[][] meetings){if(meetings==null)throw new IllegalArgumentException("Meetings cannot be null");int[][] a=new int[meetings.length][2];for(int i=0;i<a.length;i++){if(meetings[i]==null||meetings[i].length<2||meetings[i][1]<meetings[i][0])throw new IllegalArgumentException("Invalid meeting interval");a[i]=new int[]{meetings[i][0],meetings[i][1]};}Arrays.sort(a,(x,y)->Integer.compare(x[0],y[0]));PriorityQueue<Integer> ends=new PriorityQueue<>();int max=0;for(int[] m:a){while(!ends.isEmpty()&&ends.peek()<=m[0])ends.remove();ends.add(m[1]);max=Math.max(max,ends.size());}return max;}
  public static void main(String[] args){System.out.println("Meeting rooms required: "+minimumRooms(new int[][]{{0,30},{5,10},{15,20}}));}
}
