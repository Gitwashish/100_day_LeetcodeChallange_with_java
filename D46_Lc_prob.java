// LCproblemNo:316
import java.util.Stack;
public class D46_Lc_prob {
    public static String removeDuplicateLetters(String s) {
      int[] last = new int[26];
      boolean[] visited = new boolean[26];
      for(int i=0;i<s.length();i++){
        last[s.charAt(i)-'a'] = i;
      } 
      Stack<Character> stack = new Stack<>();

      for(int i=0;i<s.length();i++){
        char c = s.charAt(i);
        if(visited[c-'a']) continue;
        while(!stack.isEmpty() && stack.peek()>c && last[stack.peek()-'a']>i){
            visited[stack.pop()-'a'] = false;
        }
        stack.push(c);
        visited[c-'a'] = true;
      }
      StringBuilder result = new StringBuilder();
      for(char c:stack){
        result.append(c);
      }
      return result.toString();
}
    public static void main(String args[]){
        String s = "bcabc";
        System.out.println(removeDuplicateLetters(s));
    }

}