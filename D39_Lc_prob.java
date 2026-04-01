// LCproblemNo:232

//implement queue using stack
// queue= fifo [fornt se delete back se insert] stack= lifo [back insert and back delete]
import java.util.Stack;
public class D39_Lc_prob{
    static class QueueStack{
        private Stack<Integer> inStack;
        private Stack<Integer> outStack;

        public QueueStack(){
        inStack = new Stack<>();
        outStack = new Stack<>();
        }
        public void push(int x){
        inStack.push(x);
        }
        public int pop(){
        if(outStack.isEmpty()){
            while(!inStack.isEmpty()){
                outStack.push(inStack.pop());
            }
        }
        return outStack.pop();

        }
        public int peek(){
         if(outStack.isEmpty()){
            while(!inStack.isEmpty()){
                outStack.push(inStack.pop());
            }
        }
        return outStack.peek();

        }
        public boolean empty(){
        return inStack.isEmpty() && outStack.isEmpty();
        }
}
public static void main(String args[]){
    QueueStack qs = new QueueStack();
    qs.push(10);
    qs.push(20);
    System.out.println(qs.empty());
    System.out.println(qs.peek());
}   


}

