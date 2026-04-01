// LCproblemNo:704
public class D21_Lc_prob{
    public static void main(String args[]){
        int[] arr = {2,4,5,6,7,8};
        int target = 8; 
        System.out.println(search(arr,target));
    }
    public static int search(int[] arr,int target){
        int left =0;
        int right=arr.length-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }

        }
        return -1;        
    }
}