import java.util.HashMap;

class Solution {
    public int solution(String[][] clothes) {
        HashMap<String,Integer> numOfTypes = new HashMap<String,Integer>();
        int answer = 1;
        for(int i=0;i<clothes.length;i++){
            String type = clothes[i][1];
            numOfTypes.put(type,(numOfTypes.getOrDefault(type,0)+1));
        }
        for(int n:numOfTypes.values())      
            answer*= n+1;
        return answer-1;
    }
}