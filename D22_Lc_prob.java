// LCproblemNo:34
import java.util.Arrays;
public class D22_Lc_prob{
    public static void main(String args[]){
        //non-decresing or incresing sorted array
        int[] arr = {1,2,3,4,4,4,6};
        int target = 9;
        System.out.println(Arrays.toString(solution(arr,target)));

    }
    public static int[] solution(int[] arr,int target){
        int[] ans = new int[2];
        int left = 0;
        int right = arr.length-1;
        int mid=0;
        while(left<=right){
            mid = left +(right-left)/2;
            if(arr[mid] == target){
                ans[0] = mid;
                break;
            }else if(arr[mid]>target){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
          if(ans[0]==0){
            ans[0]=-1;
            ans[1]=-1;
            return ans;
        }   
        int i=mid; 
        while(arr[i] == target){
            i++;
        }
        ans[1] = i-1;
        return ans;
    }
}