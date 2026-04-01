// LCproblemNo. :989

import java.util.Arrays;

public class D7_Lc_prob{
    public static void main(String args[]){
        int[] numArr = {9,9,9}; 
        int k = 1;  //and:{9,1,3}

        int[] ans = sumArrInt(numArr,k);
        System.out.println(Arrays.toString(ans)); 


    }
    static int[] sumArrInt(int[] numArr, int k){
     
        double num = 0;
        int i=0;
        while(i<numArr.length){
            double t = numArr[i]*Math.pow(10,(numArr.length-i-1));
            num = num + t;
            i++;
        }
        double newNum = num + k; 
      
        int[] ans = new int[numArr.length];
    
        int j =0;
        while(j<ans.length){
            ans[numArr.length-1-j] = (int)newNum%10;
            newNum = newNum/10;
            j++;
        } 

        return ans;

    }
}