// LCproblemNo:179
import java.util.Arrays;
public class D32_Lc_prob{
  public static void to_String(int[] arr){
    String[] Strar = new String[arr.length];
    int j=0;
    while(j<=arr.length-1){
        Strar[j] = String.valueOf(arr[j]);
        j++;
    }
     Arrays.sort(Strar);
        String str ="";
        int i=Strar.length-1;
        while(i>=0){
            str += Strar[i];
            i--;
        }
        System.out.println(str);


  }
    public static void main(String args[]){
        int[] arr ={9,3,6,34,2,7,5};    //97653432
        to_String(arr);

    }
}