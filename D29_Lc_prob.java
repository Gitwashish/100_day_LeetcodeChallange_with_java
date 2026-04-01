// LCproblemNo:53
public class D29_Lc_prob{
    public static void main(String args[]){
        int[] arr = {2,7,-5,1,2,-2,1,4};//10
       System.out.println(sumMax_subAray(arr));
    }
    static int sumMax_subAray(int[] nums){    
       int maxSum = nums[0];
       int currSum = nums[0];
       for(int i=1;i<nums.length;i++){
        currSum = Math.max(nums[i],currSum+nums[i]);
        maxSum = Math.max(maxSum,currSum);
       }
       return maxSum;
    }
}