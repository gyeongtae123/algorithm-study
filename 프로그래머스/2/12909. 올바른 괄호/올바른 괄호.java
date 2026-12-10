import java.util.Stack;

class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int is = 0;
        Stack<Integer> stack = new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='('){
                stack.push(1);
            }
            else if(c==')'){ 
                if(stack.empty()){
                    answer = false;
                    is = 1;
                    break;
                }
                else
                    stack.pop();
            }
        }
        if(is==0){
            if(stack.empty()) answer = true;
            else answer = false;
        }
        return answer;
    }
}