// LCproblemNo:334
import java.util.Arrays;
public class D18_Lc_prob{
    public static void main(String args[]){
        int[] arr = {0,2,2};
        System.out.println(checkTriplet(arr));
    }
    public static boolean checkTriplet(int[] arr){
        int hyppoSqr =0;
        int biggest = 0;
        int helpArr[] = new int[2];
        for(int i=biggest+1;i<=arr.length-1;i++){
            if(arr[biggest]<arr[i]){
                biggest = i;
            }            
        }
        for(int j=0;j<=arr.length-1;j++){
            if(j != biggest){
                hyppoSqr += arr[j]*arr[j];
            }
        }
        if(hyppoSqr==arr[biggest]*arr[biggest]){
            return true;
        }
        return false;
        


    }
}