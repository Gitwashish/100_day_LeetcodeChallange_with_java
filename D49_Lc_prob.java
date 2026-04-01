// LCproblemNo:394

import java.util.Stack;

public class D49_Lc_prob {
    public static String decodeString(String s) {
        Stack<StringBuilder> stringStack = new Stack<>();
        Stack<Integer> numStack = new Stack<>();
        StringBuilder currentString = new StringBuilder();
        int currentNum = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                
                currentNum = currentNum * 10 + (c - '0');
            } else if (c == '[') {
                
                numStack.push(currentNum);
                stringStack.push(currentString);
                currentString = new StringBuilder(); // Reset current string
                currentNum = 0; // Reset current number
            } else if (c == ']') {
                
                int repeatCount = numStack.pop();
                StringBuilder prevString = stringStack.pop();
                
                for (int i = 0; i < repeatCount; i++) {
                    prevString.append(currentString);
                }
                currentString = prevString; // Set the current string to the updated value
            } else {
                
                currentString.append(c);
            }
        }

        return currentString.toString();
    }

    public static void main(String[] args) {
        
        String s = "3[a]2[bc]";
        System.out.println(decodeString(s));  // Output: "aaabcbc"
    }
}