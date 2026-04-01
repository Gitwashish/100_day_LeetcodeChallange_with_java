// LCproblemNo:225

public class D38_Lc_prob{
    public static class QueueStack{
        int front=-1;
        int rear=-1;
        int[] Queue = new int[100];

        public void push(int num){
            if(front==-1){
                front=rear=0;
                Queue[rear] = num;
            }else{
                rear++;
                Queue[rear] = num;
            }
        }
        public int pop(){
            int temp = Queue[rear];     
            rear--;
            return temp;
        }
        public int top(){
            return Queue[rear];
        }
        public boolean empty(){
            if(front==-1 || front>rear){
                return true;
            }
            return false;            
        }
    }

public static void main(String args[]){

    QueueStack qs = new QueueStack();
    qs.push(10);
    qs.push(20);
    qs.push(30);
    System.out.println(qs.top());
    qs.pop();
    System.out.println(qs.empty());
    qs.pop();
    System.out.println(qs.top());
    
}


}