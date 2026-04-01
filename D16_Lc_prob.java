// LCproblemNo:747

public class D16_Lc_prob{
    public static void main(String args[]){
        int arr[] = {2,9,3,1};
        System.out.println(xyz(arr));
    
    }
    public static int xyz(int arr[]){
        int largetIndx = 0;
        int i=1;
        while(i<arr.length){
            if(arr[largetIndx] < arr[i]){
                largetIndx = i;
            }
            i++;
        }
         int j=0;
        while(j<arr.length){
            if(j!=largetIndx && arr[j]*2 > arr[largetIndx]){
                return -1;
            }
            j++;
        }
        return largetIndx;
    } 
         
    }
