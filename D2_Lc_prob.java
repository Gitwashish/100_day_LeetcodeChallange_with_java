//power of 2 or not
public class D2_Lc_prob{

    public static void main(String[] args){
        int val = 1;
        System.out.println(isPower2(val));
        
    }
    static boolean isPower2(int val){
        if(val<1){
            return false;
        }
        while(val%2==0){
            val = val/2;
        }
        if(val==1){
            return true; 
        }else{
            return false;
        }
    }
}