class Solution {
    public int dfs(int i, int j, int arr[], int dp[][])
    {
        if(i > j)
            return 0;
        if(dp[i][j] != -1)
            return dp[i][j];
        int max = (int)-1e9;
        for(int ind=i; ind<j+1; ind++){
            int a = (arr[i-1] * arr[ind] * arr[j+1]) + dfs(i, ind-1, arr, dp) + dfs(ind+1, j, arr, dp);
            max = Math.max(max, a);
        }
        dp[i][j] = max;
        return max;
    }
    public int maxCoins(int[] nums)
    {
        int arr[] = new int[nums.length+2];
        arr[0] = 1;
        arr[arr.length-1] = 1;
        for(int i=1; i<arr.length-1; i++){
            arr[i] = nums[i-1];
        }
        int dp[][] = new int[arr.length][arr.length];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(1, arr.length-2, arr, dp);
        return a;
    }
}