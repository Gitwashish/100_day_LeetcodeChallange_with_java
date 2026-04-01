// LCproblemNo:11
import java.util.Arrays;

public class D17_Lc_prob{
    public static void main(String args[]){
       int heights[] = {2,5,1,9,10,7};
       System.out.println(greatArea(heights));
    }

    public static int greatArea(int heights[]){
       int length; //gap
       int breath; //smaller of the two       
       //utility varables
       int fvol[] = new int[9];
       int finalpushVol=0;
       int checkVol=0;
       //ans varable
       int ans = 0;

       int i = 0;
       while(i<heights.length-1){
            int j = i+1;
            while(j<=heights.length-1){
                //getting breath
                if(heights[i]<heights[j]){
                    breath = heights[i];
                }else{
                    breath=heights[j];
                }
                //getting length = index gap
                length = j-i;
                //calculate area
                checkVol = length*breath;
                if(checkVol>finalpushVol){
                    finalpushVol = checkVol;
                }

                j++;
            }
            fvol[i] = finalpushVol;  
            i++;
        }
        
        //getting maximum area
        int k = 0;
        while(k<=fvol.length-1){
            if(fvol[k] > ans){
                ans = fvol[k];
            }
            k++;
        }
    return ans;

    }
 }
   
         

 