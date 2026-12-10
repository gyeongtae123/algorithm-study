import java.util.HashSet;
class Solution {
    public int solution(String dirs) {
        HashSet<String> visitedPaths = new HashSet<>();
        int[] position = {0,0};
        for(int i=0;i<dirs.length();i++){
            char c = dirs.charAt(i);
            int[] next= new int[2];
            next[0] = position[0];
            next[1] = position[1];
            String path;
            if(c=='U'||c=='R'){
                if((position[0]==5&&c=='R')||(position[1]==5&&c=='U'))
                    continue;
                if(c=='R')      next[0]++;
                else if(c=='U') next[1]++;
                path = "("+position[0]+","+position[1]+"), ("+next[0]+","+next[1]+")";
                visitedPaths.add(path);
            }
            else{
                if((position[0]==-5&&c=='L')||(position[1]==-5&&c=='D'))
                    continue;
                if(c=='L')      next[0]--;
                else if(c=='D') next[1]--;
                path = "("+next[0]+","+next[1]+"), ("+position[0]+","+position[1]+")";
                visitedPaths.add(path);
            }
            position[0] = next[0];
            position[1] = next[1];
        }
        return visitedPaths.size();
    }
}