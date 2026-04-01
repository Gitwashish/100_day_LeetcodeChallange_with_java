// LCproblemNo:912
// 1.divide untill each subarray has exactly 1 element
// 2.conquer each halves by sorting each halves
// 3.merge them all 


import java.util.Arrays;
public class D28_Lc_prob{

    public static int[] mergeSort(int[] arr){
        int left =0;
        int right=arr.length-1;        
        merge_divide_sort(arr,left,right);
        return arr;
    }
    private static void merge_divide_sort(int[] arr,int left, int right){
        if(left==right){
            return;
        }
        int mid = left+(right-left)/2;
        merge_divide_sort(arr,left,mid);
        merge_divide_sort(arr,mid+1,right);
        sort_merge(arr,left,mid,right);
    }
    private static int[] sort_merge(int[] arr, int left, int mid, int right){       
        int[] temp = new int[right-left+1];
        int i=left;
        int k =0;
        int j=mid+1;
        while(i<=mid && j<=right){
            if(arr[i]<=arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j]; 
                j++;
            }
            k++;
        }
        while(j<=right){
            temp[k] = arr[j];
            j++;
            k++;
        }
        while(i<=mid){
            temp[k] = arr[i];
            i++;
            k++; 
        }
         // Copy the sorted elements back into the original array
        for( i =0;i<temp.length;i++){
            arr[left+i] = temp[i];        
        }
        return arr;
    } 
    

    public static void main(String args[]){
        int[] arr = {1,3,2,5,4};
        System.out.println(Arrays.toString(mergeSort(arr)));
        


    }
}