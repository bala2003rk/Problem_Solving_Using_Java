package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.List;
/** Partitions a string so each character occurs in at most one partition. */
public class P18 {
  public static List<Integer> partitionLabels(String text){if(text==null)throw new IllegalArgumentException("Text cannot be null");int[] last=new int[Character.MAX_VALUE+1];for(int i=0;i<text.length();i++)last[text.charAt(i)]=i;List<Integer> out=new ArrayList<>();int start=0,end=0;for(int i=0;i<text.length();i++){end=Math.max(end,last[text.charAt(i)]);if(i==end){out.add(end-start+1);start=i+1;}}return out;}
  public static void main(String[] args){System.out.println("Partition lengths: "+partitionLabels("ababcbacadefegdehijhklij"));}
}
