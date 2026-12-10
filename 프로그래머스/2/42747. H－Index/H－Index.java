import java.util.Arrays;
class Solution {
    public int solution(int[] citations) {
        Arrays.sort(citations);
        int answer;
        for(answer=1;answer<=citations.length;answer++){
            int index = citations.length - answer;
            if(citations[index]<answer) break;
        }
        return answer-1;
    }
}