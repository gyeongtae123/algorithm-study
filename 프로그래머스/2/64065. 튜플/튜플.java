import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
class Solution {
    public int[] solution(String s) {
        ArrayList<Integer> answer = new ArrayList<>();
        s = s.substring(2,s.length()-2);
        String[] temp = s.split("(\\}\\,\\{)");
        Arrays.sort(temp,(a,b)->Integer.compare(a.length(),b.length()));
        for(int index=0;index<temp.length;index++){
            String[] nums = temp[index].split(",");
            for(int i=0;i<nums.length;i++){
                int element = Integer.parseInt(nums[i]);
                if(!answer.contains(element)){
                    answer.add(element);
                    break;
                }
            }
        }
        return  answer.stream().mapToInt(i->i).toArray();  
    }
}
