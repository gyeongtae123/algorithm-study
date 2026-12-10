import java.util.HashMap;
class Solution {
    public int solution(String str1, String str2) {
        double intersection = 0;
        double union = 0;
        HashMap<String,Integer> element1 = new HashMap<>();
        HashMap<String,Integer> element2 = new HashMap<>();
        for(int i=0;i<str1.length()-1;i++){
            String temp  = str1.substring(i,i+2).toLowerCase();
            temp = temp.replaceAll("[^a-zA-Z]","0");
            if(temp.contains("0")) continue;
            element1.put(temp,element1.getOrDefault(temp,0)+1);
        }
        for(int i=0;i<str2.length()-1;i++){
            String temp  = str2.substring(i,i+2).toLowerCase();
            temp = temp.replaceAll("[^a-zA-Z]","0");
            if(temp.contains("0")) continue;
            element2.put(temp,element2.getOrDefault(temp,0)+1);
        }
        for(String temp:element1.keySet()){
            if(element2.containsKey(temp)){
                union += Math.max(element1.get(temp),element2.get(temp));
                intersection += Math.min(element1.get(temp),element2.get(temp));
            }
            else
                union+=element1.get(temp);
        }
        for(String temp:element2.keySet()){
            if(!element1.containsKey(temp))
                union+=element2.get(temp);    
        }
        int answer;
        if(union==0) answer = 65536;
        else answer = (int)(65536*intersection/union);
        
        return answer;
    }
}