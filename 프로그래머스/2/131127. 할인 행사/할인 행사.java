import java.util.HashMap;
import java.util.Collections;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        int matches = 0;
        HashMap<String,Integer> wants = new HashMap<>();
        HashMap<String,Integer> product = new HashMap<>();
        for(int i=0;i<want.length;i++){
            for(int j=0;j<number[i];j++)
                wants.put(want[i],wants.getOrDefault(want[i],0)+1);
        }
        for(int i=0;i<10;i++)
            product.put(discount[i],product.getOrDefault(discount[i],0)+1);
        if(wants.equals(product)) answer++;
        for(int i=10;i<discount.length;i++){
            product.put(discount[i-10],product.get(discount[i-10])-1);
            if(product.get(discount[i-10])<1) product.remove(discount[i-10]);
            product.put(discount[i],product.getOrDefault(discount[i],0)+1);
            if(wants.equals(product)) answer++;
        }
        return answer;
    }
}