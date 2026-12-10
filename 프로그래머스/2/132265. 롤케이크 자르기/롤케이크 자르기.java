import java.util.HashSet;
import java.util.HashMap;
class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        HashSet<Integer> chul = new HashSet<>();
        HashMap<Integer,Integer> brother = new HashMap<>();
        for(int i:topping)
            brother.put(i,brother.getOrDefault(i,0)+1);
        for(int i=0;i<topping.length;i++){
            int element = topping[i];
            if(brother.containsKey(element)){
                brother.put(element,brother.get(element)-1);
                if(brother.get(element)==0)
                    brother.remove(element);
            }
            chul.add(element);
            if(chul.size()==brother.size())
                answer++;
        }
        return answer;
    }
}