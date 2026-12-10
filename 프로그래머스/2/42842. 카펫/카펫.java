class Solution {
    public int[] solution(int brown, int yellow) {
        int width =0;
        int height=0;
        while(width<Math.sqrt(yellow)){
            width++;
            if((yellow%width)!=0) continue;
            height = yellow/width;
            int temp = 4+width*2+height*2;
            if(temp==brown) break;
        }
        int[] answer = new int[2];
        answer[0] = Math.max(width,height)+2;
        answer[1] = Math.min(width,height)+2;
        return answer;
    }
}