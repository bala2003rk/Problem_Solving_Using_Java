package Problem_Solving_Using_Java.Greedy;
/** Determines whether every lemonade customer receives correct change. */
public class P15 {
  public static boolean canGiveChange(int[] bills){if(bills==null)throw new IllegalArgumentException("Bills cannot be null");int five=0,ten=0;for(int b:bills){if(b==5)five++;else if(b==10){if(five==0)return false;five--;ten++;}else if(b==20){if(ten>0&&five>0){ten--;five--;}else if(five>=3)five-=3;else return false;}else throw new IllegalArgumentException("Bills must be 5, 10, or 20");}return true;}
  public static void main(String[] args){System.out.println("Can provide change: "+canGiveChange(new int[]{5,5,5,10,20}));}
}
