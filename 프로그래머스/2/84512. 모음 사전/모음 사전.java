import java.util.HashMap;
class Solution {
    public int solution(String word) {
        StringBuilder dictionary = new StringBuilder("A");
        char[] vowels = {'A','E','I','O','U'};
        HashMap<Character,Integer> order = new HashMap<>();
        order.put('A',0);
        order.put('E',1);
        order.put('I',2);
        order.put('O',3);
        int answer=1;
        while(true){
            if(dictionary.toString().equals(word)) break;   
            if(dictionary.length()!=5) dictionary.append("A");
            else{
                int lastIndex = dictionary.length()-1;
                if(dictionary.charAt(lastIndex)=='U'){
                    dictionary = reduceLen(dictionary);        
                    lastIndex = dictionary.length()-1;
                }
                char temp = vowels[order.get(dictionary.charAt(lastIndex))+1];
                dictionary.setCharAt(lastIndex,temp);
            }
            answer++;
        }
        return answer;
    }
    public StringBuilder reduceLen(StringBuilder dictionary){        
        int lastIndex = dictionary.length()-1;
        StringBuilder temp = new StringBuilder("");
        temp.append(dictionary.substring(0,lastIndex));
        lastIndex = temp.length()-1;
        if(temp.charAt(lastIndex)=='U')
            temp = reduceLen(temp);
        return temp;
    } 
}