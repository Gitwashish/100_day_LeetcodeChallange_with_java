// LCproblemNo:2089
import java.util.Arrays;
public class D31_Lc_prob{
    public static int[] targetIndex(int[] arr,int target){
    int smallerCount = 0;
    int targetCount = 0;

    for (int num : arr) {                  // for(num:arr){} is equivalent to for(int i = 0; i < arr.length; i++){int num = arr[i]}
                                           // its like for each
        if (num < target) smallerCount++;
        else if (num == target) targetCount++;
    }

    int[] ans = new int[targetCount];
    for (int i = 0; i < targetCount; i++) {
        ans[i] = smallerCount + i;
    }

    return ans;
}


    public static void main(String args[]){
        int[] arr =  {1,2,3,2,4,3,5};
        int target = 3;        
        System.out.println(Arrays.toString(targetIndex(arr,target)));
    }
}