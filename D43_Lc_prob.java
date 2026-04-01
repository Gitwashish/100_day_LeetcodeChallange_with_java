// LCproblemNo:724

public class D43_Lc_prob {
    public static int pivotIndex(int[] nums){
        int totalSum = 0;
        for(int num:nums){
            totalSum += num;
        }
        int leftSum = 0;
        for(int i=0;i<nums.length;i++){
            int rightSum = totalSum-leftSum-nums[i];
            if(leftSum == rightSum){
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
    public static void main(String args[]){
        int[] arr = {1,7,3,11,6,5};

        System.out.println(pivotIndex(arr));
    }

}
