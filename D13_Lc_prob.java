// LCproblemNo:167

public class D13_Lc_prob{
    public static void main(String args[]){
        int numbers = {2,3,4,14,5,6};
        int target = 11;
        twoSum(number, target);
    }
    public int[] twoSum(int[] numbers, int target) {
        int[] res = new int[2];
        for(int i=0;i<numbers.length-1;i++){
            int k=i+1;
            while(k<numbers.length){
                if(numbers[i]+numbers[k]==target){
                    res[0] = i+1;
                    res[1] = k+1;
                    return res;
                }
                k++;
            }
            
        }

        return res;
    }
}