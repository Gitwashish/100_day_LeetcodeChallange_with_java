//sum of two array index element 
//arr.length --> to get array length
import java.util.Arrays;

public class D6_Lc_prob{
    public static void main(String[] args){
        int arr[] = {1,2,3,4,10};
        int target = 14;
       twoIntSum(arr,target);
       
    }
    static void twoIntSum(int[] arr, int target){
         int j = 0;
        while(j<arr.length-1){
            for(int i=j+1;i<=arr.length-1;i++){
                if(arr[j]+arr[i]==target){
                    System.out.println("[" + j + "," + i + "]");
                    return;
                }
            }
            j++;
        }
        System.out.println("Nhi mila!");
        
    }
}