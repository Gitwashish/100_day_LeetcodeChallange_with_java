//fibbo of a number
public class D3_Lc_prob{

    public static void main(String[] args){

    //    System.out.println(FibbRecNum(8));
       System.out.println(FibbNum(8));
        
    };
    //sol:1 using reccursion
    static int FibbRecNum(int val){
        if(val <=1){
            return val;
        }
        return FibbRecNum(val-1) + FibbRecNum(val-2);
        
    }

    // sol:2 without reccursion
    static int FibbNum(int val){
       if(val<=1){
        return val;
       }
       int fTerm = 0;
       int sTerm = 1;
       for(int i =1;i<=val;i++){
            int tTerm = fTerm + sTerm;
            fTerm = sTerm;
            sTerm = tTerm;
       }
       return fTerm;
      
    }
}