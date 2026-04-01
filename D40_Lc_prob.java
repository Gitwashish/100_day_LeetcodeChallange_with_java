// LCproblemNo:128
import java.util.HashSet;

public class D40_Lc_prob {

    public static int longestConsecutive(int[] nums) {

        if (nums.length == 0) return 0;

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Start only if it's the beginning of a sequence
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String args[]) {
        int[] arr = {1, 23, 24, 22, 2, 7};
        System.out.println(longestConsecutive(arr));
    }
}