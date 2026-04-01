// LCproblemNo:162
//to get the peak element
public class D24_Lc_prob{
        public static int peak(int[] arr){
        int left =0;
        int right = arr.length-1;
        int mid = left + (right-left)/2;
        while(left<right){
            if(arr[mid]>arr[mid+1]){
                right = mid;
                mid = left + (right-left)/2;
            }else{
                left = mid+1;
                mid = left + (right-left)/2;
            }            
        }
        return left;
    }

    public static void main(String args[]){
        int[] arr = {1,3,2,4,1};
        System.out.println(peak(arr));

    }
  
}