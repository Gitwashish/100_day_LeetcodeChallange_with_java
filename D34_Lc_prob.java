// LCproblemNo:66
import java.util.Arrays;
public class D34_Lc_prob{
    public static int[] sumArr(int[] arr){                
        int i=arr.length-1;
        int carry=0;
        while(i>=0){
            if(i==arr.length-1){
                if(arr[i]+1==10){
                    arr[i] = 0;
                    carry=1;
                }else{
                    arr[i] = arr[i]+1;
                }
            }else if(carry!=0){
                 if(arr[i]+carry==10){
                    arr[i] = 0;
                 }else{
                    arr[i] = arr[i]+carry;
                    carry =0;
                 }              
            }                 
            i--;  
        }
        if(carry==1){
            int[] temp = new int[arr.length+1];
            temp[0] = 1;
            int j=1;
            while(j<=temp.length-1){
                temp[j] = arr[j-1] ;
                j++;                
            }
            return temp;
        }
        return arr;

        
    }
    public static void main(String args[]){
        // int[] arr = {1,2,3};//124
        int[] arr = {9,9,9};//1000

        System.out.println(Arrays.toString(sumArr(arr)));
 
    }
}