class Solution {
    public int dfs(int i, int j, int arr[], int dp[][])
    {
        if(i > j)
            return 0;
        if(dp[i][j] != -1)
            return dp[i][j];
        int min = (int)1e9;
        for(int ind=i; ind<j+1; ind++){
            int a = (arr[j+1] - arr[i-1]) + dfs(i, ind-1, arr, dp) + dfs(ind+1, j, arr, dp);
            min = Math.min(min, a);
        }
        dp[i][j] = min;
        return min;
    }
    public int minCost(int n, int[] cuts)
    {
        int arr[] = new int[cuts.length+2];
        arr[arr.length-1] = n;
        for(int i=1; i<arr.length-1; i++){
            arr[i] = cuts[i-1];
        }
        Arrays.sort(arr);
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