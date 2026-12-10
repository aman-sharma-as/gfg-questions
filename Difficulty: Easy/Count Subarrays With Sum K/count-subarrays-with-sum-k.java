class Solution {
    public static int subArraySum(int[] arr, int k) {
        int[] p = new int[arr.length];
        p[0] = arr[0];
        int count = 0;
        for(int i = 1; i < arr.length; i++){
            p[i] = arr[i] + p[i - 1];
        }
        
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        frequencyMap.put(0,1);
        
        for(int j = 0; j < p.length; j++){
            int required = p[j] - k;
            
            if(frequencyMap.containsKey(required)){
                count += frequencyMap.get(required);
            }
            
            frequencyMap.put(p[j], frequencyMap.getOrDefault(p[j], 0) + 1);
        }
        
        return count;
    }
}
