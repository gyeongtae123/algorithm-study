import java.util.HashSet;

class Solution {
    public int solution(int[] elements) {
        HashSet<Integer> sums = new HashSet<>();
        int len = elements.length;
        for(int front=0;front<len;front++){
            int sum=0;
            for(int nums=1;nums<=len;nums++){
                int nextIndex = (front+nums-1)%len;
                sum+=elements[nextIndex];
                sums.add(sum);
            }
        }
        return sums.size();
    }
}