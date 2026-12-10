class Solution {
    public int solution(int n) {
        int answer = 0;
        for(int front = 1;front<=n/2;front++){
            int sum = front;
            for(int rear = front+1;rear<n;rear++){
                sum+=rear;
                if(sum==n){
                    answer++;
                    break;
                }
                else if(sum>n) break;
            }
        }
        return answer+1;
    }
}