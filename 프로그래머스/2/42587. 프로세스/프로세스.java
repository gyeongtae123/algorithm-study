import java.util.Queue;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Collections;

class Solution {
    public int solution(int[] priorities, int location) {
        Queue<Integer> queue = new LinkedList<>();
        Integer[] temp = new Integer[priorities.length];
        for(int i=0;i<priorities.length;i++)
            temp[i]=priorities[i];
        Arrays.sort(temp,Collections.reverseOrder());
        int size = priorities.length;
        for(int i:priorities) 
            queue.add(i);
        int tIndex=0;
        while(true){
            int n = queue.remove();
            if(temp[tIndex]==n){//나간 상황
                if(location==0) break;
                else{ 
                    location--;
                    size--;
                    tIndex++;
                }
            }
            else{//다시 들어오는 상황
                if(location==0){
                    location+=size-1;
                }
                else{
                    location--;
                    
                }
                queue.add(n);
            }
        }
        int answer = tIndex+1;
        return answer;
    }
}