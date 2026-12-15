class Solution {
    public boolean canSplit(int arr[]) {
        int[] p = new int[arr.length];
        p[0] = arr[0];
        
        
        for(int i = 1; i < arr.length; i++){
            p[i] = p[i-1] + arr[i];
        }
        int maxSum = p[arr.length - 1];
        
        if(maxSum % 2 != 0)
            return false;
        
        maxSum /= 2;
        for(int j = 0; j < p.length; j++){
            if(p[j] == maxSum)
                return true;
        }
        return false;
    }
}