package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Checks whether one person can attend every meeting. */
public class P23 {
  public static boolean canAttendAll(int[][] meetings){if(meetings==null)throw new IllegalArgumentException("Meetings cannot be null");int[][] a=new int[meetings.length][2];for(int i=0;i<a.length;i++){if(meetings[i]==null||meetings[i].length<2||meetings[i][1]<meetings[i][0])throw new IllegalArgumentException("Invalid meeting interval");a[i]=new int[]{meetings[i][0],meetings[i][1]};}Arrays.sort(a,(x,y)->{int c=Integer.compare(x[0],y[0]);return c!=0?c:Integer.compare(x[1],y[1]);});for(int i=1;i<a.length;i++)if(a[i][0]<a[i-1][1])return false;return true;}
  public static void main(String[] args){System.out.println("Can attend all meetings: "+canAttendAll(new int[][]{{0,30},{5,10},{15,20}}));}
}
