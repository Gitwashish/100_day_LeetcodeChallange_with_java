// LCproblemNo: -

//#Overview --median of two sorted array
//given two sorted array we have to merge them again in sorted manner and have to find median
//n1={1,2},n2={3}==>{1,2,3} -->med: 2.0, n1={1,4},n2={3,5}==>{1,3,4,5}--> med: (3+4)/2
//Note: return in decimal

import java.util.Arrays;
public class D9_Lc_prob{
    public static void main(String args[]){
        int[] arr1 = {1,2,3};
        int[] arr2 = {4,5,7,9,11};
        System.out.println((retnMed(arr1,arr2)));

       
    }
    
    public static double retnMed(int[] arr1,int[] arr2){
        double med;    
        int[] mixArr = new int[arr1.length + arr2.length];
        int x=0;
        int i=0;
        int j=0;
        while(x<=mixArr.length-1){
            if(i==arr1.length || j==arr2.length){
                if(i==arr1.length){
                    while(x<=mixArr.length-1){
                        mixArr[x] = arr2[j];
                        j=j+1;
                        x=x+1;
                    }
                }else if(j==arr2.length){
                    while(x<=mixArr.length-1){
                        mixArr[x] = arr1[i];
                        i=i+1;
                        x=x+1;
                    }
                }
            }else{
            if(arr1[i]<arr2[j]){
                mixArr[x] = arr1[i];
                x = x+1;
                i= i+1;
            }else{
                mixArr[x] = arr2[j];
                j=j+1;
                x=x+1;
            }
            }
        }
        // return mixArr;
        
        if(mixArr.length%2==0){
            int ix1 = mixArr.length/2;
            med = (mixArr[ix1] + mixArr[ix1-1])/2.0;

        }else{
            med = mixArr[mixArr.length/2];
        }

        return med;
    }

} 