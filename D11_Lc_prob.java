// LCproblemNo: 27
import java.util.Arrays;

public class D11_Lc_prob{
    public static void main(String args[]){
      int[] nums = {2,3};
      int val = 2;
      int k =  removeElement(nums,val);
      System.out.println(k);
      // System.out.println(Arrays.toString(removeElement(nums,val)));
      
    }

  static int removeElement(int[] nums,int val){
    int count=0;
    for(int i= nums.length-1;i>=0;i--){      
      if(nums[i]==val && i==nums.length-1){
        count++;
        nums[i] = val+1;        
      }else if(nums[i] == val){
        count++;
        int k=i;
        while(k<nums.length-1){
          nums[k] = nums[k+1];
          k++;
        }
      }
    }

    return nums.length-count;
    // return nums;
  }
}