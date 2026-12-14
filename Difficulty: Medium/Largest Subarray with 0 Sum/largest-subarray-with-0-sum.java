class Solution {
    int maxLength(int arr[]) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, -1);
        
        int[] p = new int[arr.length];
        p[0] = arr[0];
        
        for(int i = 1; i < arr.length; i++){
            p[i] = p[i-1] + arr[i];
        }
        
        int maxLen = Integer.MIN_VALUE;
        
        for(int j = 0; j < p.length; j++){
            int sum = p[j] - 0;
            
            if(mp.containsKey(sum)){
                int required = mp.get(sum);
                required += 1;
                int length = j - required + 1;
                
                maxLen = Math.max(maxLen, length);
            }
            if(mp.containsKey(p[j]) == false){
                mp.put(p[j], j);
            }
        }
        
        return maxLen == Integer.MIN_VALUE ? 0 : maxLen;
    }
}