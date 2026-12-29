package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Finds the minimum boats when each boat carries at most two people. */
public class P13 {
  public static int minimumBoats(int[] people,int limit){if(people==null||limit<0)throw new IllegalArgumentException("Invalid people or limit");int[] w=people.clone();for(int x:w)if(x<0||x>limit)throw new IllegalArgumentException("Person exceeds boat limit");Arrays.sort(w);int i=0,j=w.length-1,boats=0;while(i<=j){if(i<j&&(long)w[i]+w[j]<=limit)i++;j--;boats++;}return boats;}
  public static void main(String[] args){System.out.println("Boats required: "+minimumBoats(new int[]{3,2,2,1},3));}
}
