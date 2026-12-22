class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] queries) {
        // code here
        int[] prefixArr = new int[arr.length];
        prefixArr[0] = arr[0];
        
        for(int i = 1; i < arr.length; i++){
            prefixArr[i] = prefixArr[i-1] + arr[i];
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < queries.length; i++){
            int left = queries[i][0];
            int right = queries[i][1];
            int sum;
            if(left <= 0)
                sum = prefixArr[right];
            else{
                sum = prefixArr[right] - prefixArr[left - 1];
            }
            result.add(sum);
        }
        
        return result;
    }
}