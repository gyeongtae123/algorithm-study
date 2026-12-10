import java.util.Stack;
class Solution {
    public int solution(String s) {
        
        int answer = 0;
        String temp = s+s;
        if(s.length()%2==1) return answer;
        for(int i=0;i<s.length();i++){
            boolean isPlus = true;
            Stack<Character> stack = new Stack<>();
            for(int j=i;j<i+s.length();j++){
                char c = temp.charAt(j);
                if(c=='['||c=='('||c=='{')
                    stack.push(c);
                else{
                    if(stack.empty()){ 
                        isPlus = false;
                        break;
                    }
                    char open = stack.pop();
                    if((c==']'&&open!='[')||
                       (c=='}'&&open!='{')||
                       (c==')'&&open!='(')){ 
                        isPlus = false;
                        break;
                    }   
                }
            }
            if(isPlus) {
                System.out.println(i);
                answer++;
            }
        }
        return answer;
    }
}