// LCproblemNo:319

public class D15_Lc_prob{
    public static void main(String args[]){
        System.out.println(bulbSwitch(3));
    }
    public static int bulbSwitch(int n){
        // on-off-on-off-on..
        int count = 0;
        int i=1;
        while(i*i<=n){
            if(i*i<= n){
                count++;
            }
            i++;
        }
        return count;

        
    }
         
    }
