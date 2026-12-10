import java.util.HashSet;

class Solution {
    public int[] solution(int n, String[] words) {
        HashSet<String> hs = new HashSet<>();
        int playerNum=0;
        int turn=1;
        boolean isSuccess = true;
        char preRear = words[0].charAt(0);
        for(int i=0;i<words.length;i++){
            String word = words[i];
            playerNum = i%n+1;
            if(i!=0&&i%n==0) 
                turn++;
            if(hs.contains(word)){
                isSuccess = false;
                break;
            }
            if(preRear!=word.charAt(0)){
                isSuccess = false;
                break;
            }
            preRear = word.charAt(word.length()-1);
            hs.add(word);
        }
        if(isSuccess)
            playerNum = turn = 0;
        int[] answer = {playerNum,turn};
        return answer;
    }
}