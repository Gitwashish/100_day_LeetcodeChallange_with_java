// LCproblemNo:2529

public class D33_Lc_prob{
    public static int count(int[] arr){
        int negCount=0;
        int posCount=0;
        int i=0;
        while(arr[i]<0){
            negCount++;
            i++;
        }
        i=arr.length-1;
        while(arr[i]>0){
            posCount++;
            i--;
        }
        if(posCount>negCount){
            return posCount;
        }
        return negCount;
    }
    public static void main(String args[]){
        int[] arr = {-4,-3,-2,-1,0,0,1,2,3};
        System.out.println(count(arr));

    }
} 