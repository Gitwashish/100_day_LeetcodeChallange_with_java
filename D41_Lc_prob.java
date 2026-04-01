// LCproblemNo:287

public class D41_Lc_prob {
    public static int findDuplicate(int[] nums){
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            int el = nums[i];
            el = Math.abs(el);

            if(nums[el]>0){
                nums[el] = -nums[el];
            }else{
                ans = el;
                break;
            }
        }
        for(int i=0;i<nums.length;i++){
            nums[i] = Math.abs(nums[i]);
        }
        return ans;
    }
    public static void main(String args[]){
        int[] arr = {1,3,4,2,2};
        System.out.println(findDuplicate(arr));
    }
}

    