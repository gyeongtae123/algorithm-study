import java.util.Arrays;

class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        Arrays.sort(people);
        int front = 0;
        int rear = people.length-1;
        boolean isTwo=false;
        while(front<rear){
            int sum = people[front] + people[rear];
            isTwo = false;
            if(sum<=limit){
                front++;
                isTwo = true;
            }
            rear--;
            answer++;
        }
        if(!isTwo) answer++;
        else if(front==rear) answer++;
        return answer;
    }
}