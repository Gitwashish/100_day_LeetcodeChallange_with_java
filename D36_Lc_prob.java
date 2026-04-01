// LCproblemNo:1491 --you can read problem desc in chatgpt

//* new #idea unlocked we can return multiple variable of same type from java function using this:
    //return new int[]{minSala,maxSala};


public class D36_Lc_prob{
    public static int AvgSalay(int[] arr){
        int totalSalary = 0;
        int n = arr.length;
        int minSala =arr[0];
        int maxSala =arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>maxSala){
                maxSala = arr[i];
            }else if(arr[i]<minSala){
                minSala = arr[i];
            }
        }
        for (int j=0;j<n;j++){
            totalSalary += arr[j];
        }
        int netSalary = totalSalary - (minSala + maxSala);

        return netSalary/(n-2);
        

    }
    public static void main(String args[]){
        int[] salary = {2000,3000,10000,1000,8000,6000};
        System.out.println(AvgSalay(salary));
    }
}