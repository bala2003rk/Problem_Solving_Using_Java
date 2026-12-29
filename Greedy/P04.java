package Problem_Solving_Using_Java.Greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/** Schedules profitable unit-duration jobs by deadline. */
public class P04 {
  public static final class Job { public final String id; public final int deadline,profit; public Job(String id,int deadline,int profit){this.id=id;this.deadline=deadline;this.profit=profit;} public String toString(){return id;} }
  public static List<Job> scheduleJobs(Job[] jobs){if(jobs==null)throw new IllegalArgumentException("Jobs cannot be null");Job[] sorted=jobs.clone();for(Job j:sorted)if(j==null||j.id==null||j.deadline<0)throw new IllegalArgumentException("Invalid job");Arrays.sort(sorted,(a,b)->{int c=Integer.compare(b.profit,a.profit);return c!=0?c:a.id.compareTo(b.id);});int max=0;for(Job j:sorted)max=Math.max(max,Math.min(j.deadline,jobs.length));Job[] slots=new Job[max+1];for(Job j:sorted)if(j.profit>0)for(int s=Math.min(j.deadline,max);s>0;s--)if(slots[s]==null){slots[s]=j;break;}List<Job> result=new ArrayList<>();for(int s=1;s<slots.length;s++)if(slots[s]!=null)result.add(slots[s]);return result;}
  public static void main(String[] args){List<Job> s=scheduleJobs(new Job[]{new Job("a",2,100),new Job("b",1,19),new Job("c",2,27),new Job("d",1,25),new Job("e",3,15)});int p=0;for(Job j:s)p+=j.profit;System.out.println("Scheduled jobs: "+s+", total profit: "+p);}
}
