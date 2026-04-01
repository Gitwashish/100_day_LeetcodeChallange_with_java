 // LCproblemNo:1800
 import java.util.*;
 public class D19_Lc_prob{
    public static void main(String args[]){        
       int[] arr = {1,3,4,2,5,7,1};
       System.out.println(maxAsending(arr));

    }
    static int maxAsending(int[] arr){
        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i-1]){
                currSum += arr[i];
            }else{
                currSum = arr[i];
            }
            maxSum = Math.max(maxSum,currSum);            
        }
        return maxSum;    
    }
 }