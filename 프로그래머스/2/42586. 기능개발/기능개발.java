import java.util.ArrayList;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] requiredTimes = new int[progresses.length];
        for(int i=0;i<requiredTimes.length;i++){
            int n = 100-progresses[i];
            if(n%speeds[i]!=0) requiredTimes[i] = n/speeds[i]+1;
            else requiredTimes[i] = n/speeds[i];
        }//오류 없음
        int temp=requiredTimes[0];
        int size=1,completion=1;
        ArrayList<Integer> arl = new ArrayList<>();
        for(int i=1;i<requiredTimes.length;i++){
            if (temp>=requiredTimes[i]) completion++;
            else {
                size++;
                arl.add(completion);
                completion=1;
                temp = requiredTimes[i];
            }
        }
        arl.add(completion);
        int[] answer = new int[size];
        for(int i=0;i<size;i++)
            answer[i]=arl.get(i);
        return answer;
    }
}