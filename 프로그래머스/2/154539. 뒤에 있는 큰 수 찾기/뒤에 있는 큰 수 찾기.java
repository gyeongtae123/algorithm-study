import java.util.ArrayDeque;
class Solution {
    public int[] solution(int[] numbers) {
        int[] answer = new int[numbers.length];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<numbers.length;i++){
            while(!stack.isEmpty()&&numbers[stack.peekLast()]<numbers[i]){
                int index = stack.removeLast();
                answer[index] = numbers[i];
            }
            stack.addLast(i);
        }
        while(!stack.isEmpty()){
            int index = stack.removeLast();
            answer[index] = -1;
        }
        return answer;
    }
}