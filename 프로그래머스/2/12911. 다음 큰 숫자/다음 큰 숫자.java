class Solution {
    public int solution(int n) {
        int numOfOne = Integer.bitCount(n);
        int answer = n+1;
        while(true){
            if(Integer.bitCount(answer)==numOfOne)
                break;
            answer++;
        }
        return answer;
    }
}