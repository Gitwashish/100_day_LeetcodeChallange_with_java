// LCproblemNo:75
//dutch national flag 
// 0->red, 1->blue, 2->white
import java.util.Arrays;
public class D27_Lc_prob{
    public static int[] sort_colors(int[] arr){
        int n = arr.length; 
        int left =0;
        int right = n-1;
        int mid=0;

        while(mid<=right){
            if(arr[mid]==0){
                //sawap with left
                int temp = arr[mid];
                arr[mid] = arr[left];
                arr[left] = temp;
                left++;
                mid++;
            }else if(arr[mid]==2){
                //swap with right
                int temp = arr[mid];
                arr[mid] = arr[right];
                arr[right] = temp;
                right--;    
                mid++;            
            }else{
                mid++;
            }
        }
      
        return arr;         
    }
    public static void main(String args[]){
        int[] arr = {2}; 
        System.out.println(Arrays.toString(sort_colors(arr)));
    }
}