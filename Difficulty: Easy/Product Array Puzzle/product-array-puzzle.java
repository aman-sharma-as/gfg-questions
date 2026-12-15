class Solution {
    public static int[] productExceptSelf(int arr[]) {
        int[] res = new int[arr.length];
        int maxProduct = 1, hasZero = 0;
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0)
                maxProduct *= arr[i];
            else
                hasZero++;
        }
        
        for(int i = 0; i < arr.length; i++){
            if(hasZero > 1)
                res[i] = 0;
            else if(arr[i] == 0 && hasZero == 1)
                res[i] = maxProduct;
            else if(arr[i] != 0 && hasZero == 1)
                res[i] = maxProduct * 0;
            else
                res[i] = maxProduct / arr[i];
        }
        
        return res;
    }
}
