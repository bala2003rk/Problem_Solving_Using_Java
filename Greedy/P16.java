package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Maximizes the number of children satisfied by cookies. */
public class P16 {
  public static int maximumSatisfied(int[] greed,int[] cookies){if(greed==null||cookies==null)throw new IllegalArgumentException("Inputs cannot be null");int[] g=greed.clone(),c=cookies.clone();for(int x:g)if(x<0)throw new IllegalArgumentException("Greed cannot be negative");for(int x:c)if(x<0)throw new IllegalArgumentException("Cookie size cannot be negative");Arrays.sort(g);Arrays.sort(c);int child=0;for(int size:c)if(child<g.length&&size>=g[child])child++;return child;}
  public static void main(String[] args){System.out.println("Children satisfied: "+maximumSatisfied(new int[]{1,2,3},new int[]{1,1}));}
}
