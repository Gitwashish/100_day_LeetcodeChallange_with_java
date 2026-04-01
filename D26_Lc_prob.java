// LCproblemNo:540

//observation1: no. of element in array is always odd
//observation2: as array is sorted single elemnnt always come at even index

public class D26_Lc_prob{
    static int singleAppr(int[] nums){
      int left = 0;
    int right = nums.length - 1;

    while (left < right) {
        int mid = left + (right - left) / 2;

        // Ensure mid is even,if not then make it.
        if (mid % 2 == 1) {
            mid--;
        }
        if (nums[mid] == nums[mid + 1]) {
            left = mid + 2;
        } else {
            right = mid;
        }
    }

    return nums[left];
}
    public static void main(String args[]){
        int[] arr = {2,2,3,3,5,5,7,9,9};
        System.out.println(singleAppr(arr));
    }
}