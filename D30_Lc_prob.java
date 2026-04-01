// LCproblemNo:42
public class D30_Lc_prob {
    public static int volume(int[] arr){
        int left =0;
        int right=arr.length-1;
        int leftMax=0;
        int rightMax=0;
        int volume=0;

        while(left<right){
            if(arr[left]<arr[right]){
                if(arr[left]>=leftMax){
                    leftMax = arr[left];
                }else{
                    volume += leftMax - arr[left];
                }
                left++;
            }else{
                if(arr[right]>=rightMax){
                    rightMax=arr[right];
                }else{
                    volume +=rightMax - arr[right];
                }
                right--;
            }
        }
        return volume;


    }


    public static void main(String[] args) {
        int[] heights = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(volume(heights)); 
    }
}
