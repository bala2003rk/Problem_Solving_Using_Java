package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Finds the minimum platforms needed for all trains. */
public class P05 {
  public static int minimumPlatforms(int[] arrivals,int[] departures){if(arrivals==null||departures==null||arrivals.length!=departures.length)throw new IllegalArgumentException("Mismatched train arrays");int[] a=arrivals.clone(),d=departures.clone();for(int i=0;i<a.length;i++)if(d[i]<a[i])throw new IllegalArgumentException("Departure precedes arrival");Arrays.sort(a);Arrays.sort(d);int ended=0,current=0,max=0;for(int arrival:a){while(ended<d.length&&d[ended]<arrival){ended++;current--;}current++;max=Math.max(max,current);}return max;}
  public static void main(String[] args){System.out.println("Platforms required: "+minimumPlatforms(new int[]{900,940,950,1100,1500,1800},new int[]{910,1200,1120,1130,1900,2000}));}
}
