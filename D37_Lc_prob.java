// LCproblemNo:155

// stack-- lifo  // D37_Lc_prob == minStack

//using Arrays

public class D37_Lc_prob{
    public static class MinStack{              
        int j=-1;
        int[] minStack = new int[100];    
        int[] Minarr = new int[100];
        int x = -1;


        public void push(int num){           
            j++;
            minStack[j] = num; 
             if(x == -1){
                x++;
                Minarr[x] = num;
            }else if(num <= Minarr[x]){
                x++;
                Minarr[x] = num;
            }
                    
        }
        public int pop(){
            int temp = minStack[j];
            if(temp==Minarr[x]){                
                x--;
            }
            j--;        
            return temp;
        }
        public int top(){
            return minStack[j];
        }
        public int getMin(){   
            return Minarr[x];
        }

    }


    public static void main(String args[]){
        int[] arr = {10,8,6,5,2};
        MinStack ms = new MinStack();
        ms.push(6);
        ms.push(10);
        ms.push(4);
        ms.push(8);
        System.out.println(ms.top());
        System.out.println(ms.getMin());
        ms.pop();
        System.out.println(ms.top());
        ms.pop();
        System.out.println(ms.getMin());
        System.out.println(ms.top());
                
    }
}