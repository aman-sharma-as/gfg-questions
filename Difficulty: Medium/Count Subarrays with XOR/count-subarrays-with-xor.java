class Solution {
    public long subarrayXor(int arr[], int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int count = 0;
        
        mp.put(0, 1);
        
        int[] p = new int[arr.length];
        p[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            p[i] = p[i-1] ^ arr[i];
        }
        
        for(int j = 0; j < p.length; j++){
            int required = k ^ p[j];
            if(mp.containsKey(required)){
                count += mp.get(required);
            }
            mp.put(p[j], mp.getOrDefault(p[j], 0) + 1);
        }
        
        return count;
    }
}