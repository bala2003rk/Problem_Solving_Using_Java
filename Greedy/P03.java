package Problem_Solving_Using_Java.Greedy;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
/** Builds optimal prefix-free Huffman codes from symbol frequencies. */
public class P03 {
  private static final class Node { final char symbol, minSymbol; final int frequency; final Node left, right; Node(char s, int f, Node l, Node r) { symbol=s; frequency=f; left=l; right=r; minSymbol=l==null?s:(char)Math.min(l.minSymbol,r.minSymbol); } }
  public static Map<Character,String> buildCodes(Map<Character,Integer> frequencies) {
    if (frequencies == null) throw new IllegalArgumentException("Frequencies cannot be null");
    PriorityQueue<Node> q = new PriorityQueue<>((a,b)->{int c=Integer.compare(a.frequency,b.frequency); return c!=0?c:Character.compare(a.minSymbol,b.minSymbol);});
    for (Map.Entry<Character,Integer> e : frequencies.entrySet()) { if(e.getKey()==null||e.getValue()==null||e.getValue()<=0) throw new IllegalArgumentException("Frequencies must be positive"); q.add(new Node(e.getKey(),e.getValue(),null,null)); }
    if(q.isEmpty()) return new HashMap<>(); while(q.size()>1){Node a=q.remove(),b=q.remove();q.add(new Node('\0',Math.addExact(a.frequency,b.frequency),a,b));}
    Map<Character,String> codes=new HashMap<>(); assign(q.remove(),"",codes); return codes;
  }
  private static void assign(Node n,String prefix,Map<Character,String> out){if(n.left==null){out.put(n.symbol,prefix.isEmpty()?"0":prefix);return;}assign(n.left,prefix+"0",out);assign(n.right,prefix+"1",out);}
  public static void main(String[] args){Map<Character,Integer> f=new HashMap<>();f.put('a',5);f.put('b',9);f.put('c',12);f.put('d',13);f.put('e',16);f.put('f',45);System.out.println("Huffman codes: "+buildCodes(f));}
}
