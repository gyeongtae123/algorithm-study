import java.util.ArrayDeque;
import java.util.Iterator;
class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        ArrayDeque<Integer> indexes = new ArrayDeque<>();
        for(int i=0;i<prices.length;i++){
            while(!indexes.isEmpty()&&prices[indexes.peekLast()]>prices[i]){
                int preIndex = indexes.removeLast();
                answer[preIndex] = i - preIndex;
            }
            indexes.addLast(i);     
        }
        while(!indexes.isEmpty()){
            int i = indexes.removeLast();
            answer[i] = answer.length-1-i;
        }
        return answer;
    }
}