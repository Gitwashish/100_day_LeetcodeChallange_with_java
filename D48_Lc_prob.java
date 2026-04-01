// LCproblemNo:443

public class D48_Lc_prob {
    public static int compress(char[] chars){
        int index =0;
        int i =0;
        while(i<chars.length){
            char current = chars[i];
            int count = 0;
            while(i<chars.length && chars[i] == current){
            i++;
            count++;
            }
            chars[index++] = current;
            if(count>1){
                String num = String.valueOf(count);
                for(char c : num.toCharArray()){
                    chars[index++] = c;
                }
            }
        }
        return index;
    }

    public static void main(String args[]){
        char[] arr = {'a','a','b','b','c','c','c'};
        System.out.println(compress(arr));
    }

}