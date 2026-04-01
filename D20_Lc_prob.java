// LCproblemNo:1394
import java.util.HashMap;
import java.util.Map;
public class D20_Lc_prob{
    public static void main(String args[]){
        int[] arr = {1,2,2,44,4,4,3,3,3,3};
        System.out.println(findLucky(arr));

       




    }
    static int findLucky(int[] arr){
        Map<Integer,Integer> freq = new HashMap<>();
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        int result =-1;
        for(int num : freq.keySet()){
            if(num==freq.get(num)){
                result = Math.max(result,num);
            }
        }
        return result;
    }
}

