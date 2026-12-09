class Solution {
    public int countKdivPairs(int[] arr, int k) {
        int count = 0;
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        
        for(int i = 0; i < arr.length; i++){
            int real = arr[i] % k;
            
            int required = k - real;
            required %= k;
            
            if(frequencyMap.containsKey(required)){
                count += frequencyMap.get(required);
            }
            
            frequencyMap.put(real, frequencyMap.getOrDefault(real, 0) + 1);
        }
        
        return count;
    }
}