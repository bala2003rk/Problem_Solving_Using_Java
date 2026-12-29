package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Maximizes truck units by loading box types with most units first. */
public class P25 {
  public static long maximumUnits(int[][] boxTypes,int truckSize){if(boxTypes==null||truckSize<0)throw new IllegalArgumentException("Invalid box types or truck size");int[][] a=new int[boxTypes.length][2];for(int i=0;i<a.length;i++){if(boxTypes[i]==null||boxTypes[i].length<2||boxTypes[i][0]<0||boxTypes[i][1]<0)throw new IllegalArgumentException("Invalid box type");a[i]=new int[]{boxTypes[i][0],boxTypes[i][1]};}Arrays.sort(a,(x,y)->Integer.compare(y[1],x[1]));long total=0;for(int[] t:a){int loaded=Math.min(truckSize,t[0]);total+=(long)loaded*t[1];truckSize-=loaded;if(truckSize==0)break;}return total;}
  public static void main(String[] args){System.out.println("Maximum units: "+maximumUnits(new int[][]{{1,3},{2,2},{3,1}},4));}
}
