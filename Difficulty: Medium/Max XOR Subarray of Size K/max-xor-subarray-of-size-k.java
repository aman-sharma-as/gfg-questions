class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {
        int xorSum = arr[0], maxXor;
        
        for(int i = 1; i < k; i++){
            xorSum = xorSum ^ arr[i];
        }
        
        maxXor = xorSum;
        
        for(int i = k; i < arr.length; i++){
            xorSum = xorSum ^ arr[i];
            xorSum = xorSum ^ arr[i - k];
            
            maxXor = Math.max(maxXor, xorSum);
        }
        
        return maxXor;
    }
}
