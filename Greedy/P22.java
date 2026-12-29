package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/** Greedy change-making for canonical coin systems. */
public class P22 {
  /** Returns coins in descending order; throws if exact change is impossible. */
  public static List<Integer> makeChange(int[] denominations,int amount){if(denominations==null||amount<0)throw new IllegalArgumentException("Invalid denominations or amount");int[] coins=denominations.clone();for(int c:coins)if(c<=0)throw new IllegalArgumentException("Denominations must be positive");Arrays.sort(coins);List<Integer> result=new ArrayList<>();for(int i=coins.length-1;i>=0;i--)while(amount>=coins[i]){result.add(coins[i]);amount-=coins[i];}if(amount!=0)throw new IllegalArgumentException("Amount cannot be made with these denominations");return Collections.unmodifiableList(result);}
  public static void main(String[] args){System.out.println("Coins for 93: "+makeChange(new int[]{1,5,10,25},93));}
}
