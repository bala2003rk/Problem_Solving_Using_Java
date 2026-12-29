package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Finds the minimum arrows needed to burst every balloon interval. */
public class P12 {
  public static int minimumArrows(int[][] balloons){if(balloons==null)throw new IllegalArgumentException("Balloons cannot be null");int[][] a=new int[balloons.length][2];for(int i=0;i<a.length;i++){if(balloons[i]==null||balloons[i].length<2||balloons[i][1]<balloons[i][0])throw new IllegalArgumentException("Invalid balloon interval");a[i]=new int[]{balloons[i][0],balloons[i][1]};}Arrays.sort(a,(x,y)->Integer.compare(x[1],y[1]));int count=0;long position=Long.MIN_VALUE;for(int[] x:a)if(count==0||x[0]>position){count++;position=x[1];}return count;}
  public static void main(String[] args){System.out.println("Minimum arrows: "+minimumArrows(new int[][]{{10,16},{2,8},{1,6},{7,12}}));}
}
