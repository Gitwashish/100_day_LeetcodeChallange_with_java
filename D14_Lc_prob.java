// LCproblemNo:238

import java.util.Arrays;

public class D14_Lc_prob{
    public static void main(String args[]){
        int[] nums = {1,2,3,4};
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }
    //self-try
    // public static int[] productExceptSelf(int[] nums) {
    //     int[] arr = new int[nums.length];        
    //     for(int i=0;i<nums.length;i++){    
    //         int acc=1;
    //         int j=0;
    //         while(j<nums.length){
    //             if(j != i){
    //                 acc = acc*nums[j];
    //             }
    //             j++;
    //         }
    //         arr[i] = acc;            
    //     }
    //     return arr;      
    // }

    // tutorial
    public static int[] productExceptSelf(int[] nums){
        int n = nums.length;
        int right[] = new int[n];
        int pro = 1;
        for(int i=n-1;i>=0;i--){
            pro = pro*nums[i];
            right[i] = pro;
        }

        int ans[] = new int[n];
        int left = 1;
        for(int i=0;i<n-1;i++){
            int val = left * right[i+1];
            ans[i] = val;
            left = left * nums[i];
        }
        ans[n-1] = left;
        
        return ans;

    }
} 