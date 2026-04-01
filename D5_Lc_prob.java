//water bottle problem
public class D5_Lc_prob{
    public static void main(String[] args){
        int numBottle = 15; 
        int numExchange = 4; 
        System.out.println(numBottleCanDrink(numBottle,numExchange));

        

    };
    //self tried
    // static double numBottleCanDrink(double fillbottle, double needEmptyBottle){
    //     double emptyAfterDrinkBottle = 0;
    //     double netBottleToDrink = 0;
    //     netBottleToDrink += fillbottle;
    //     emptyAfterDrinkBottle = fillbottle;
    //     while(fillbottle !=0){
    //         fillbottle = Math.floor(emptyAfterDrinkBottle/needEmptyBottle);
    //         double rem = (emptyAfterDrinkBottle)%(needEmptyBottle);
    //         netBottleToDrink += fillbottle;
    //         emptyAfterDrinkBottle = fillbottle + rem;
    
    //     }
    //     return netBottleToDrink;        
        
    // }

    //sol:1
    static int numBottleCanDrink(int numBottle, int numExchange){
        int ans = numBottle;
        while(numBottle>=numExchange){
            int newBottle = numBottle/numExchange;
            int remBottle = numBottle%numExchange;
            ans = ans + newBottle;
            numBottle = newBottle + remBottle;
        }
        return ans;
    }
}
