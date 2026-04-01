// LCproblemNo:215
import java.util.Arrays;
public class D35_Lc_prob{
    public static int Kthlargest(int[] arr ,int k){
        mergeSort(arr);
        int i = arr.length-1;
        while(k !=0){
            k--;
            i--;
        }


        return arr[i+1];
    }

    //for sorting 
    public static int[] mergeSort(int[] arr){ 
        merge_divide(arr,0,arr.length-1);
        return arr;
    }
    public static void merge_divide(int[] arr,int left,int right){
        if(left==right) return;
        int mid = left+(right-left)/2;
        merge_divide(arr,left,mid);
        merge_divide(arr,mid+1,right);
        merge_sort(arr,left,mid,right);
    }
    public static int[] merge_sort(int[] arr,int left,int mid,int right){
        int[] temp = new int[right-left+1];
        int i=left;
        int j = mid+1;
        int k=0;
        while(i<=mid&&j<=right){
            if(arr[i]<arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k] = arr[i];
            i++;
            k++;
        }
        while(j<=right){
            temp[k] = arr[j];
            j++;
            k++;
        }
        for(i=0;i<=temp.length-1;i++){
            arr[left+i] = temp[i];
        }
        return arr;
    }

    public static void main(String args[]){
        int[] arr = {1,4,2,6,5,11,7};
        int k = 2; //3rd largest number from array

        System.out.println(Kthlargest(arr,k));
    }

}