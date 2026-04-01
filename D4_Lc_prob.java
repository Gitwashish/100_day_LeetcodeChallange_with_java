//tribonnaci of a number
public class D4_Lc_prob{
    public static void main(String[] args){
        System.out.println(TriBonacci(4));
        
    }
    //sol:1
    static int TriBonacci(int val){
        if(val<=1){
            return val;
        }else if(val==2){
            return 1;
        }
        int firstT=0;
        int secondT=1;
        int thirdT=1;
        int forthT;
        for(int i=1;i<=val;i++){
            forthT = firstT+secondT+thirdT;
            firstT=secondT;
            secondT=thirdT;
            thirdT=forthT;
        }
        return firstT;
    }
}