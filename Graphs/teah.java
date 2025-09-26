import java.util.*;

class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        int[] ln = new int[n+1];
        int max=0;

        Set<Integer> rem = new HashSet<>();

        for(int[] f:friendships){
            if(!hasCommon(languages[f[0]-1],languages[f[1]-1])){
                rem.add(f[0]-1);
                rem.add(f[1]-1);
            }
        }

        for(int i:rem){
            for(int l:languages[i]){
                ln[l]++;
                max=Math.max(ln[l],max);
            }
        }
        return rem.size()-max;
    }

    private boolean hasCommon(int[] arr1,int[] arr2){
        for(int i:arr1){
            for(int j:arr2){
                if(i==j) return true;
            }
        }
        return false;
    }
    
    
}



