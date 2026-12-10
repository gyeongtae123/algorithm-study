class Solution {
    public String solution(String s) {
        s = s.toLowerCase();
        char[] answer = new char[s.length()];
        char pre=s.charAt(0);
        if(Character.getType(s.charAt(0))==Character.LOWERCASE_LETTER)
            answer[0] = Character.toUpperCase(s.charAt(0));
        else
            answer[0] = s.charAt(0);
        for(int i=1;i<s.length();i++){
            char c = s.charAt(i);
            if(pre==' '&&Character.getType(c)==Character.LOWERCASE_LETTER)
                answer[i] = Character.toUpperCase(c);
            else
                answer[i] = c;
            pre = c;
        }
        return String.valueOf(answer);
    }
}