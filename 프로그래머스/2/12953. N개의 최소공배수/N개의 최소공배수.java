class Solution {
    public int solution(int[] arr) {
        int answer = 0;
        for(int i=0;i<arr.length-1;i++){
            int min = Math.min(arr[i],arr[i+1]);
            int gcd;
            while(min>1){
                if(arr[i]%min==0&&arr[i+1]%min==0){
                    gcd = min;
                    break;
                }
                min--;
            }
            answer = (arr[i]*arr[i+1])/min;
            arr[i+1] = answer;
        }
        return answer;
    }
}