// LCproblemNo:977
import java.util.Arrays;

public class D12_Lc_prob{
    public static void main(String args[]){
        int[] nums = {1,4,2,5};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }


    public static int[] sortedSquares(int[] nums){
    // squre kro
    for (int i = 0; i < nums.length; i++) {
        nums[i] = nums[i] * nums[i];
    }
    // sort karo
    for (int j = 0; j < nums.length - 1; j++) {
        int minIndx = j;
        int x = j + 1;
        while (x < nums.length) {
            if (nums[x] < nums[minIndx]) {
                minIndx = x;
            }
            x++;
        }

        int temp = nums[j];
        nums[j] = nums[minIndx];
        nums[minIndx] = temp;
    }
    return nums;
    }

    //sol2:
    
}

