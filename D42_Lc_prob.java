// LCproblemNo:1046
import java.util.*;

public class D42_Lc_prob {
    public static int lastStoneWeight(int[] stones){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int el:stones){ //adding element of array to pq
           pq.add(el);
        }
        while(pq.size()>1){
            int max = pq.remove();
            int smax = pq.remove();
            int nstone = max - smax;
            if(nstone!=0){
                pq.add(nstone);
            }
        }
        if(pq.size()==0){
            return 0;
        }else{
            return pq.remove();
        }
    }
    public static void main(String args[]){
        int[] stones = {2,7,4,1,8,1};
        System.out.println(lastStoneWeight(stones));

    } 
}