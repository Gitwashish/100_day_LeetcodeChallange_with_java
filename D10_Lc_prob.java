// LCproblemNo:268 

import java.util.Arrays;

public class D10_Lc_prob{
    public static void main(String args[]){
        int[] num = {1,0,2,3,4};
        System.out.println(missNum(num));



    }
    public static int missNum(int[] num){
        int swt = 0; //utility variable
        //sorting the num array
        int i=0;
        while(i<num.length-1){
            for(int j=i+1;j<num.length;j++){
                if(num[i]>num[j]){
                    int temp = num[i];
                    num[i] = num[j];
                    num[j] = temp;
                    i++;
                    swt = 1;
                }
             }
             if(swt==0){
             i++;
             }
             swt=0;
        }
        int Checkval = 0;
        for(int k=0;k<num.length;k++){
            if(num[k] != Checkval){
                return Checkval;
            }
            Checkval=Checkval+1;
        }

        return num[num.length-1]+1;
    }
}