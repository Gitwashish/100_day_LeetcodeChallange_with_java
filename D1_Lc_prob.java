//check Palindrome or not

public class D1_Lc_prob{

    public static void main(String[] args){
        int val = 13420; //input val to check
        // System.out.println(checkPalindrome1(val));
        // System.out.println(checkPalindrome2(val));
        System.out.println(revNum(val));


    }

    //check palindrome sol:1(conversion to string)
        static boolean checkPalindrome1(int val){
            if(val<0){
                return false;
            }
            String valStr = Integer.toString(val);
            while(valStr.length() >=2){
                if(valStr.charAt(0)==valStr.charAt(valStr.length()-1)){
                    valStr = valStr.substring(1,valStr.length()-1);
                    
                }else{
                    return false;
                }
            }
            return true;
        }

    //sol:2(without convertion)
    static boolean checkPalindrome2(int val){
        //if neagtive never be a palindrome
        if(val<0){
            return false;
        }
        //if val and rev of val is equal then it is a palindrome
        if(val == revNum(val)){
            return true;
        };
        return false;

    };

    //reverse the num
    static int revNum(int val){
        int num=val;
        int rnum=0;

        while(num>0){
            int ld = num%10;
            rnum = rnum*10 + ld;
            num = num/10;
        }
        return rnum;
    }
}
