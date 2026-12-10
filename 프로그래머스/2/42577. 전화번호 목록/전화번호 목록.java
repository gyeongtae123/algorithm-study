import java.util.HashMap;

class Solution {
    public boolean solution(String[] phone_book) {
        boolean answer = true;
        HashMap<String,Integer> hm = new HashMap<>();
        for(String s:phone_book)
            hm.put(s,1);
        for(int i=0;i<phone_book.length;i++){
            for(int j=1;j<phone_book[i].length();j++){
                String temp = phone_book[i].substring(0,j);
                if(hm.getOrDefault(temp,0)==1)answer = false;
            }
        }
        return answer;
    }
}