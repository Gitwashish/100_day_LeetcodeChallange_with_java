// LCproblemNo: 1464

import java.util.Arrays;

public class D8_Lc_prob{
    public static void main(String args[]){
        int[] val = {1,3,7,5,6}; //array
        int n = 5; //number of elemnt
        maxProductArrayIndex(val,n); 


    }
    static void maxProductArrayIndex(int[] arr,int size){
        //initiating with -1
        int max = -1; 
        int Smax = -1; //second max
        for(int i=0;i<=size-1;i++){
            if(arr[i]>max){
                Smax = max;
                max = arr[i];                
            }
            else if(arr[i]>Smax){
                Smax = arr[i];
            }
        }
        System.out.print("Maximum product of two val from Array: ");
        System.out.println(Smax*max);
    }
}
