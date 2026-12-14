class Solution {
    public int longestSubarray(int[] arr, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, -1);
        
        int[] p = new int[arr.length];
        p[0] = arr[0];
        
        int maxLen = Integer.MIN_VALUE;
        
        for(int i = 1; i < arr.length; i++){
            p[i] = p[i-1] + arr[i];
        }
        
        for(int j = 0; j < p.length; j++){
            int sum = p[j] - k;
            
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
        
        if(maxLen == Integer.MIN_VALUE)
            return 0;
        
        return maxLen;
    }
}
