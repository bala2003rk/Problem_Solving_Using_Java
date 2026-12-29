package Problem_Solving_Using_Java.Greedy;
import java.util.Arrays;
/** Assigns candies so higher-rated neighbors receive more. */
public class P14 {
  public static long minimumCandies(int[] ratings){if(ratings==null)throw new IllegalArgumentException("Ratings cannot be null");if(ratings.length==0)return 0;long[] c=new long[ratings.length];Arrays.fill(c,1);for(int i=1;i<ratings.length;i++)if(ratings[i]>ratings[i-1])c[i]=c[i-1]+1;for(int i=ratings.length-2;i>=0;i--)if(ratings[i]>ratings[i+1])c[i]=Math.max(c[i],c[i+1]+1);long total=0;for(long x:c)total+=x;return total;}
  public static void main(String[] args){System.out.println("Minimum candies: "+minimumCandies(new int[]{1,0,2}));}
}
